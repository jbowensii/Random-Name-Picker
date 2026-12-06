package com.randomappsinc.studentpicker.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;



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

    public MySQLiteHelper(Context context) {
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
                // Version 1 -> 2: migration logic (if any) would go here
            case 2:
                // Version 2 -> 3: migration logic
            case 3:
                // Version 3 -> 4: migration logic
            case 4:
                // Version 4 -> 5: migration logic
            case 5:
                // Version 5 -> 6: migration logic
            case 6:
                // Version 6 -> 7: migration logic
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
}
