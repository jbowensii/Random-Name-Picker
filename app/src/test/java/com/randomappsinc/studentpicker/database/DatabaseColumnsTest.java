package com.randomappsinc.studentpicker.database;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DatabaseColumnsTest {

    @Test
    public void idColumn() {
        assertEquals("id", DatabaseColumns.ID);
    }

    @Test
    public void listNameColumn() {
        assertEquals("list_name", DatabaseColumns.LIST_NAME);
    }

    @Test
    public void nameColumn() {
        assertEquals("name", DatabaseColumns.NAME);
    }

    @Test
    public void photoUriColumn() {
        assertEquals("photo_uri", DatabaseColumns.PHOTO_URI);
    }

    @Test
    public void presentationModeColumn() {
        assertEquals("presentation_mode", DatabaseColumns.PRESENTATION_MODE);
    }

    @Test
    public void choosingMessageColumn() {
        assertEquals("choosing_message", DatabaseColumns.CHOOSING_MESSAGE);
    }
}
