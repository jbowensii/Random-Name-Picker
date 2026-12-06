package com.randomappsinc.studentpicker.importdata;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class FileImportTypePlainTest {

    @Test
    public void textConstant() { assertEquals(0, FileImportType.TEXT); }

    @Test
    public void csvConstant() { assertEquals(1, FileImportType.CSV); }
}
