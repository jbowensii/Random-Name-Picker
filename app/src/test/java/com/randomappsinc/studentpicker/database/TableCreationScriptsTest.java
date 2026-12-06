package com.randomappsinc.studentpicker.database;

import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class TableCreationScriptsTest {

    @Test
    public void createNamesTableQuery_containsKeyColumns() {
        String query = TableCreationScripts.CREATE_NAMES_TABLE_QUERY;
        assertTrue(query.contains("CREATE TABLE"));
        assertTrue(query.contains("id"));
        assertTrue(query.contains("name"));
        assertTrue(query.contains("name_count"));
        assertTrue(query.contains("photo_uri"));
    }

    @Test
    public void createListsTableQuery_containsKeyColumns() {
        String query = TableCreationScripts.CREATE_LISTS_TABLE_QUERY;
        assertTrue(query.contains("CREATE TABLE"));
        assertTrue(query.contains("list_name"));
        assertTrue(query.contains("presentation_mode"));
        assertTrue(query.contains("names_per_group"));
        assertTrue(query.contains("number_of_groups"));
    }

    @Test
    public void createNamesInListTableQuery_containsKeyColumns() {
        String query = TableCreationScripts.CREATE_NAMES_IN_LIST_TABLE_QUERY;
        assertTrue(query.contains("CREATE TABLE"));
        assertTrue(query.contains("list_id"));
        assertTrue(query.contains("name"));
        assertTrue(query.contains("name_count"));
    }
}
