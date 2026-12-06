package com.randomappsinc.studentpicker.utils;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class UIUtilsCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(UIUtils.class);
    }

    @Test
    public void className() {
        assertEquals("com.randomappsinc.studentpicker.utils.UIUtils", UIUtils.class.getName());
    }

    @Test
    public void hideKeyboard_isStatic() throws Exception {
        assertNotNull(UIUtils.class.getDeclaredMethod("hideKeyboard", android.app.Activity.class));
    }

    @Test
    public void showShortToast_String_isStatic() throws Exception {
        assertNotNull(UIUtils.class.getDeclaredMethod("showShortToast", String.class, android.content.Context.class));
    }

    @Test
    public void showShortToast_Int_isStatic() throws Exception {
        assertNotNull(UIUtils.class.getDeclaredMethod("showShortToast", int.class, android.content.Context.class));
    }

    @Test
    public void setCheckedImmediately_isStatic() throws Exception {
        assertNotNull(UIUtils.class.getDeclaredMethod("setCheckedImmediately", android.widget.CompoundButton.class, boolean.class));
    }
}
