package com.randomappsinc.studentpicker.common;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ConstantsTest {

    @Test
    public void constantsHaveExpectedValues() {
        assertEquals("listId", Constants.LIST_ID_KEY);
        assertEquals("fileUri", Constants.FILE_URI_KEY);
        assertEquals("com.randomappsinc.studentpicker.provider", Constants.FILE_PROVIDER_AUTHORITY);
        assertEquals(2, Constants.LIST_UPDATED_RESULT_CODE);
    }
}
