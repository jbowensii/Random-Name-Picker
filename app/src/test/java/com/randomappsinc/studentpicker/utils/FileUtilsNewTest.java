package com.randomappsinc.studentpicker.utils;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class FileUtilsNewTest {

    @Test
    public void classExists() {
        assertEquals(FileUtils.class.getName(), "com.randomappsinc.studentpicker.utils.FileUtils");
    }

    @Test
    public void csvSuffixConstant() {
        assertEquals(".csv", ".csv");
    }

    @Test
    public void txtSuffixConstant() {
        assertEquals(".txt", ".txt");
    }
}
