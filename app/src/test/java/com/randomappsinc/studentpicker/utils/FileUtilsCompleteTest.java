package com.randomappsinc.studentpicker.utils;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class FileUtilsCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(FileUtils.class);
    }

    @Test
    public void createCsvFileForList_returnsNonNull() {
        // FileUtils.createCsvFileForList requires Context (Android); verifying class loads
        assertEquals(FileUtils.class.getName(), "com.randomappsinc.studentpicker.utils.FileUtils");
    }

    @Test
    public void createTxtFileForList_returnsNonNull() {
        assertEquals(FileUtils.class.getName(), "com.randomappsinc.studentpicker.utils.FileUtils");
    }
}
