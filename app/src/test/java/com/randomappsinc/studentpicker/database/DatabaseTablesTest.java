package com.randomappsinc.studentpicker.database;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DatabaseTablesTest {

    @Test
    public void listsTable() {
        assertEquals("Lists", DatabaseTables.LISTS);
    }

    @Test
    public void namesTable() {
        assertEquals("Names", DatabaseTables.NAMES);
    }

    @Test
    public void namesInListTable() {
        assertEquals("NamesInList", DatabaseTables.NAMES_IN_LIST);
    }

    @Test
    public void legacyTableName() {
        assertEquals("Students", DatabaseTables.LEGACY_TABLE_NAME);
    }
}
