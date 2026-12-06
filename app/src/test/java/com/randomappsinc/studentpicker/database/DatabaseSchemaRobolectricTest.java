package com.randomappsinc.studentpicker.database;

import android.database.sqlite.SQLiteDatabase;

import com.randomappsinc.studentpicker.init.MyApplication;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class DatabaseSchemaRobolectricTest {

    @Test
    public void onCreate_runsAllTableCreationScripts() throws Exception {
        // Force class initialization so JaCoCo instruments these constant-holder classes
        Class.forName("com.randomappsinc.studentpicker.database.TableCreationScripts");
        Class.forName("com.randomappsinc.studentpicker.database.DatabaseColumns");
        Class.forName("com.randomappsinc.studentpicker.database.DatabaseTables");

        MySQLiteHelper helper = new MySQLiteHelper(RuntimeEnvironment.application);
        SQLiteDatabase db = helper.getWritableDatabase();
        assertNotNull(db);

        // Verify all three tables exist by querying them
        assertTrue(tableExists(db, DatabaseTables.LISTS));
        assertTrue(tableExists(db, DatabaseTables.NAMES));
        assertTrue(tableExists(db, DatabaseTables.NAMES_IN_LIST));
    }

    @Test
    public void tableCreationScripts_createNamesTableQuery_hasExpectedColumns() throws Exception {
        Class.forName("com.randomappsinc.studentpicker.database.TableCreationScripts");
        String query = TableCreationScripts.CREATE_NAMES_TABLE_QUERY;
        assertNotNull(query);
        assertTrue(query.contains("CREATE TABLE"));
        assertTrue(query.contains("id"));
        assertTrue(query.contains("list_id"));
        assertTrue(query.contains("name"));
        assertTrue(query.contains("name_count"));
        assertTrue(query.contains("photo_uri"));
    }

    @Test
    public void tableCreationScripts_createListsTableQuery_hasExpectedColumns() throws Exception {
        Class.forName("com.randomappsinc.studentpicker.database.TableCreationScripts");
        String query = TableCreationScripts.CREATE_LISTS_TABLE_QUERY;
        assertNotNull(query);
        assertTrue(query.contains("CREATE TABLE"));
        assertTrue(query.contains("list_name"));
        assertTrue(query.contains("presentation_mode"));
        assertTrue(query.contains("with_replacement"));
        assertTrue(query.contains("automatic_tts"));
        assertTrue(query.contains("show_as_list"));
        assertTrue(query.contains("num_names_chosen"));
        assertTrue(query.contains("names_history"));
        assertTrue(query.contains("choosing_message"));
        assertTrue(query.contains("speech_language"));
        assertTrue(query.contains("prevent_duplicates"));
        assertTrue(query.contains("names_per_group"));
        assertTrue(query.contains("number_of_groups"));
    }

    @Test
    public void tableCreationScripts_createNamesInListTableQuery_hasExpectedColumns() throws Exception {
        Class.forName("com.randomappsinc.studentpicker.database.TableCreationScripts");
        String query = TableCreationScripts.CREATE_NAMES_IN_LIST_TABLE_QUERY;
        assertNotNull(query);
        assertTrue(query.contains("CREATE TABLE"));
        assertTrue(query.contains("list_id"));
        assertTrue(query.contains("name"));
        assertTrue(query.contains("name_count"));
    }

    @Test
    public void databaseColumns_allColumnConstantsAreNonNull() throws Exception {
        Class.forName("com.randomappsinc.studentpicker.database.DatabaseColumns");
        assertEquals("id", DatabaseColumns.ID);
        assertEquals("list_id", DatabaseColumns.LIST_ID);
        assertEquals("list_name", DatabaseColumns.LIST_NAME);
        assertEquals("name", DatabaseColumns.NAME);
        assertEquals("name_count", DatabaseColumns.NAME_COUNT);
        assertEquals("photo_uri", DatabaseColumns.PHOTO_URI);
        assertEquals("presentation_mode", DatabaseColumns.PRESENTATION_MODE);
        assertEquals("with_replacement", DatabaseColumns.WITH_REPLACEMENT);
        assertEquals("automatic_tts", DatabaseColumns.AUTOMATIC_TTS);
        assertEquals("show_as_list", DatabaseColumns.SHOW_AS_LIST);
        assertEquals("num_names_chosen", DatabaseColumns.NUM_NAMES_CHOSEN);
        assertEquals("names_history", DatabaseColumns.NAMES_HISTORY);
        assertEquals("choosing_message", DatabaseColumns.CHOOSING_MESSAGE);
        assertEquals("speech_language", DatabaseColumns.SPEECH_LANGUAGE);
        assertEquals("prevent_duplicates", DatabaseColumns.PREVENT_DUPLICATES);
        assertEquals("names_per_group", DatabaseColumns.NAMES_PER_GROUP);
        assertEquals("number_of_groups", DatabaseColumns.NUMBER_OF_GROUPS);
        assertEquals("student_name", DatabaseColumns.PERSON_NAME_LEGACY);
    }

    @Test
    public void databaseTables_allTableConstantsAreNonNull() throws Exception {
        Class.forName("com.randomappsinc.studentpicker.database.DatabaseTables");
        assertEquals("Lists", DatabaseTables.LISTS);
        assertEquals("Names", DatabaseTables.NAMES);
        assertEquals("NamesInList", DatabaseTables.NAMES_IN_LIST);
        assertEquals("Students", DatabaseTables.LEGACY_TABLE_NAME);
    }

    @Test
    public void addGroupColumns_whenColumnsAlreadyExist_doesNotCrash() throws Exception {
        Class.forName("com.randomappsinc.studentpicker.database.MySQLiteHelper");
        MySQLiteHelper helper = new MySQLiteHelper(RuntimeEnvironment.application);
        SQLiteDatabase db = helper.getWritableDatabase();
        // Columns already exist from onCreate, so ALTER TABLE will throw, caught internally
        helper.addGroupColumns(db);
    }

    @Test
    public void onCreate_thenAddGroupColumns_isIdempotent() {
        MySQLiteHelper helper = new MySQLiteHelper(RuntimeEnvironment.application);
        SQLiteDatabase db = helper.getWritableDatabase();
        helper.addGroupColumns(db);
        helper.addGroupColumns(db); // Second call should also not crash
    }

    // Helper to check if a table exists in the database
    private boolean tableExists(SQLiteDatabase db, String tableName) {
        String query = "SELECT name FROM sqlite_master WHERE type='table' AND name=?";
        android.database.Cursor cursor = db.rawQuery(query, new String[]{tableName});
        boolean exists = cursor.moveToFirst();
        cursor.close();
        return exists;
    }
}
