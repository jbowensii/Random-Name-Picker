package com.randomappsinc.studentpicker.database;

/**
 * Holds the raw CREATE TABLE SQL statements used to build the Random Name Picker database.
 * <p>
 * Keeping schema definitions here (rather than inline in MySQLiteHelper) makes it easier to
 * review the database structure at a glance and reduces the risk of typos in SQL strings.
 * <p>
 * Each field is a complete SQL statement executed once when the database is first created
 * (in {@code MySQLiteHelper.onCreate}). Column names come from {@link DatabaseColumns} and
 * table names from {@link DatabaseTables}, so renaming a column in one place updates both the
 * schema and all queries that reference it.
 * <p>
 * For a CS graduate:
 *   - PRIMARY KEY AUTOINCREMENT: each row gets a unique, ever-increasing integer ID. This is
 *     how we reference a specific list or name from other tables (foreign key behavior).
 *   - BOOLEAN NOT NULL DEFAULT 0: SQLite has no native boolean type; it stores 0 (false) or
 *     1 (true) as integers. NOT NULL DEFAULT 0 ensures every row has a value.
 *   - TEXT / INTEGER: SQLite's basic column types. Names and URIs are TEXT; counts and IDs
 *     are INTEGER.
 *   - CREATE TABLE IF NOT EXISTS: creates the table only if it doesn't already exist, so
 *     re-running onCreate is safe (though onCreate only runs once per database file).
 */
class TableCreationScripts {

    static final String CREATE_NAMES_TABLE_QUERY = "CREATE TABLE IF NOT EXISTS " + DatabaseTables.NAMES +
            "(" + DatabaseColumns.ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + DatabaseColumns.LIST_ID + " INTEGER, "
            + DatabaseColumns.NAME + " TEXT, "
            + DatabaseColumns.NAME_COUNT + " INTEGER, "
            + DatabaseColumns.PHOTO_URI + " TEXT);";

    static final String CREATE_LISTS_TABLE_QUERY = "CREATE TABLE IF NOT EXISTS "
            + DatabaseTables.LISTS + "("
            + DatabaseColumns.ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + DatabaseColumns.LIST_NAME + " TEXT, "
            + DatabaseColumns.PRESENTATION_MODE + " BOOLEAN NOT NULL DEFAULT 0, "
            + DatabaseColumns.WITH_REPLACEMENT + " BOOLEAN NOT NULL DEFAULT 0, "
            + DatabaseColumns.AUTOMATIC_TTS + " BOOLEAN NOT NULL DEFAULT 0, "
            + DatabaseColumns.SHOW_AS_LIST + " BOOLEAN NOT NULL DEFAULT 0, "
            + DatabaseColumns.NUM_NAMES_CHOSEN + " INTEGER DEFAULT 1, "
            + DatabaseColumns.NAMES_HISTORY + " TEXT, "
            + DatabaseColumns.CHOOSING_MESSAGE + " TEXT, "
            + DatabaseColumns.SPEECH_LANGUAGE + " INTEGER DEFAULT -1, "
            + DatabaseColumns.PREVENT_DUPLICATES + " BOOLEAN NOT NULL DEFAULT 0, "
            + DatabaseColumns.NAMES_PER_GROUP + " INTEGER DEFAULT 2, "
            + DatabaseColumns.NUMBER_OF_GROUPS + " INTEGER DEFAULT 1);";

    static final String CREATE_NAMES_IN_LIST_TABLE_QUERY = "CREATE TABLE IF NOT EXISTS "
            + DatabaseTables.NAMES_IN_LIST + "("
            + DatabaseColumns.LIST_ID + " INTEGER, "
            + DatabaseColumns.NAME + " TEXT, "
            + DatabaseColumns.NAME_COUNT + " INTEGER);";
}
