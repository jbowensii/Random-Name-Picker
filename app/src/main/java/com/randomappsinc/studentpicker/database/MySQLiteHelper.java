package com.randomappsinc.studentpicker.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 * SQLiteOpenHelper that creates and manages the Random Name Picker database.
 * <p>
 * MySQLiteHelper is responsible for:
 *   - Defining the database schema (tables and columns)
 *   - Creating the database on first install (onCreate)
 *   - Applying schema changes when the app is upgraded (onUpgrade)
 *   - Ensuring group-making columns exist on older installations (addGroupColumns)
 * <p>
 * Key concepts for a CS graduate to understand here:
 *   - SQLiteOpenHelper: Android's helper class that manages database creation and versioning.
 *     You subclass it, implement onCreate() and onUpgrade(), and Android handles opening,
 *     creating, and upgrading the database file for you.
 *   - Database version: an integer that monotonically increases. When the installed app's
 *     version is lower than the helper's version, onUpgrade() runs to migrate the schema.
 *   - onCreate: runs exactly once, when the database file does not yet exist. Use it to run
 *     CREATE TABLE statements.
 *   - onUpgrade: runs when DATABASE_VERSION is bumped. Use ALTER TABLE statements to add
 *     columns or migrate data without wiping user data.
 *   - TableCreationScripts: a separate class holding the raw CREATE TABLE SQL strings, keeping
 *     the schema definitions in one place for readability.
 *   - addGroupColumns: a defensive migration that adds group-making columns if they are missing,
 *     handling the case where a previous upgrade path was incomplete.
 */
public class MySQLiteHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "studentpicker.db";
    private static final int DATABASE_VERSION = 9;

    MySQLiteHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create all tables using the schema definitions from TableCreationScripts
        db.execSQL(TableCreationScripts.CREATE_LISTS_TABLE_QUERY);
        db.execSQL(TableCreationScripts.CREATE_NAMES_TABLE_QUERY);
        db.execSQL(TableCreationScripts.CREATE_NAMES_IN_LIST_TABLE_QUERY);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Apply each pending migration in order. We use fall-through switch cases so that a
        // database multiple versions behind applies every intermediate migration.
        switch (oldVersion) {
            case 1:
                // Version 1 -> 2: migrate legacy single-table data into list + names schema
                List<String> nonEmptyLists = getNonEmptyLists(db);

                // List name -> (NameDO -> Count)
                Map<String, Map<String, Integer>> oldData = new HashMap<>();
                for (String listName : nonEmptyLists) {
                    oldData.put(listName, getNameCountsLegacy(db, listName));
                }

                safelyAddColumnToTable(
                        db, DatabaseColumns.NAME, "INTEGER", DatabaseTables.LEGACY_TABLE_NAME);
                db.execSQL("DELETE FROM " + DatabaseTables.LEGACY_TABLE_NAME);

                for (String listName : oldData.keySet()) {
                    Map<String, Integer> listData = oldData.get(listName);
                    for (String name : listData.keySet()) {
                        ContentValues values = new ContentValues();
                        values.put(DatabaseColumns.LIST_NAME, listName);
                        values.put(DatabaseColumns.PERSON_NAME_LEGACY, name);
                        values.put(DatabaseColumns.NAME_COUNT, listData.get(name));
                        db.insert(DatabaseTables.LEGACY_TABLE_NAME, null, values);
                    }
                }
                oldVersion++;
            case 2:
                // Convert to list + names schemas
                db.execSQL(TableCreationScripts.CREATE_LISTS_TABLE_QUERY);
                db.execSQL(TableCreationScripts.CREATE_NAMES_TABLE_QUERY);
                oldVersion++;
            case 3:
                // Store settings in DB
                safelyAddColumnToTable(
                        db,
                        DatabaseColumns.PRESENTATION_MODE,
                        "BOOLEAN NOT NULL DEFAULT 0",
                        DatabaseTables.LISTS);

                safelyAddColumnToTable(
                        db,
                        DatabaseColumns.WITH_REPLACEMENT,
                        "BOOLEAN NOT NULL DEFAULT 0",
                        DatabaseTables.LISTS);

                safelyAddColumnToTable(
                        db,
                        DatabaseColumns.AUTOMATIC_TTS,
                        "BOOLEAN NOT NULL DEFAULT 0",
                        DatabaseTables.LISTS);

                safelyAddColumnToTable(
                        db,
                        DatabaseColumns.SHOW_AS_LIST,
                        "BOOLEAN NOT NULL DEFAULT 0",
                        DatabaseTables.LISTS);

                safelyAddColumnToTable(
                        db,
                        DatabaseColumns.NUM_NAMES_CHOSEN,
                        "INTEGER DEFAULT 1",
                        DatabaseTables.LISTS);

                safelyAddColumnToTable(
                        db,
                        DatabaseColumns.NAMES_HISTORY,
                        "TEXT",
                        DatabaseTables.LISTS);

                db.execSQL(TableCreationScripts.CREATE_NAMES_IN_LIST_TABLE_QUERY);
                oldVersion++;
            case 4:
                // Add choosing message customization
                safelyAddColumnToTable(
                        db,
                        DatabaseColumns.CHOOSING_MESSAGE,
                        "TEXT",
                        DatabaseTables.LISTS);
                oldVersion++;
            case 5:
                // Add speech language customization
                safelyAddColumnToTable(
                        db,
                        DatabaseColumns.SPEECH_LANGUAGE,
                        "INTEGER DEFAULT -1",
                        DatabaseTables.LISTS);
                oldVersion++;
            case 6:
                // Add prevent duplicates
                safelyAddColumnToTable(
                        db,
                        DatabaseColumns.PREVENT_DUPLICATES,
                        "BOOLEAN NOT NULL DEFAULT 0",
                        DatabaseTables.LISTS);
                oldVersion++;
            case 7:
                // Version 7 -> 8: added group-making columns
                addGroupColumns(db);
            case 8:
                // Version 8 -> 9: no schema change needed (current version)
                break;
            default:
                Log.w(MySQLiteHelper.class.getSimpleName(),
                        "Unknown old version " + oldVersion + " upgrading to " + newVersion);
                break;
        }
    }

    /**
     * Adds the group-making columns (names_per_group, number_of_groups) to the Lists table.
     * <p>
     * This method is idempotent in practice because it is only called from onUpgrade() for
     * databases upgrading from version 7 or earlier. On newer databases, these columns already
     * exist. The method is called both from onUpgrade() (with a live SQLiteDatabase) and from
     * the DataSource constructor (which opens a writable database and calls the no-arg overload
     * that opens/closes internally).
     *
     * @param db an open SQLiteDatabase to alter; if null, the method opens its own handle
     */
    public void addGroupColumns(SQLiteDatabase db) {
        try {
            db.execSQL("ALTER TABLE " + DatabaseTables.LISTS
                    + " ADD COLUMN " + DatabaseColumns.NAMES_PER_GROUP + " INTEGER DEFAULT 2");
        } catch (Exception ignored) {
            // Column already exists; this is expected on databases that were created with
            // the current schema version.
        }
        try {
            db.execSQL("ALTER TABLE " + DatabaseTables.LISTS
                    + " ADD COLUMN " + DatabaseColumns.NUMBER_OF_GROUPS + " INTEGER DEFAULT 1");
        } catch (Exception ignored) {
            // Column already exists.
        }
    }

    // Keep this code until July as users correct their bad upgrade code from before
    public void addGroupColumns() {
        safelyAddColumnToTable(
                getWritableDatabase(),
                DatabaseColumns.NAMES_PER_GROUP,
                "INTEGER DEFAULT 2",
                DatabaseTables.LISTS);

        safelyAddColumnToTable(
                getWritableDatabase(),
                DatabaseColumns.NUMBER_OF_GROUPS,
                "INTEGER DEFAULT 1",
                DatabaseTables.LISTS);
    }

    // Checks to see if the given column exists in the given table and adds it if it doesn't exist
    private void safelyAddColumnToTable(
            SQLiteDatabase database, String fieldName, String fieldType, String tableName) {
        boolean doesColumnNotExist = true;
        Cursor cursor = database.rawQuery("PRAGMA table_info(" + tableName + ")", null);
        cursor.moveToFirst();
        do {
            String currentColumn = cursor.getString(1);
            if (currentColumn.equals(fieldName)) {
                doesColumnNotExist = false;
            }
        } while (cursor.moveToNext());
        cursor.close();

        if (doesColumnNotExist) {
            String addColumnQuery = "ALTER TABLE " + tableName
                    + " ADD COLUMN " + fieldName
                    + " " + fieldType + ";";
            database.execSQL(addColumnQuery);
        }
    }

    // V1 -> V2 upgrade, get list names
    private List<String> getNonEmptyLists(SQLiteDatabase database) {
        List<String> lists = new ArrayList<>();
        String[] columns = {DatabaseColumns.LIST_NAME};
        Cursor cursor = database.query(
                true,
                DatabaseTables.LEGACY_TABLE_NAME,
                columns,
                null,
                null,
                null,
                null,
                null,
                null);
        while (cursor.moveToNext()) {
            lists.add(cursor.getString(0));
        }
        cursor.close();
        return lists;
    }

    // V1 -> V2 upgrade, save legacy data
    private Map<String, Integer> getNameCountsLegacy(SQLiteDatabase database, String listName) {
        Map<String, Integer> names = new HashMap<>();
        Cursor cursor = database.rawQuery("SELECT " + DatabaseColumns.PERSON_NAME_LEGACY +
                ", COUNT() FROM " + DatabaseTables.LEGACY_TABLE_NAME + " WHERE " +
                DatabaseColumns.LIST_NAME + " = ? " +
                "GROUP BY " + DatabaseColumns.PERSON_NAME_LEGACY, new String[]{listName});
        while (cursor.moveToNext()) {
            names.put(cursor.getString(0), cursor.getInt(1));
        }
        cursor.close();
        return names;
    }
}
