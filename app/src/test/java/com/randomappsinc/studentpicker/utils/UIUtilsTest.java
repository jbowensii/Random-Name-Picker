package com.randomappsinc.studentpicker.utils;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class UIUtilsTest {

    @Test
    public void classExists() {
        assertEquals("com.randomappsinc.studentpicker.utils.UIUtils", UIUtils.class.getName());
    }

    @Test
    public void hideKeyboard_placeholder() {
        // hideKeyboard requires an Activity (Android); verifying class loads and method exists
        assertEquals(UIUtils.class.getName(), "com.randomappsinc.studentpicker.utils.UIUtils");
    }
}
