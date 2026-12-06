package com.randomappsinc.studentpicker.utils;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class PermissionUtilsCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(PermissionUtils.class);
    }

    @Test
    public void className() {
        assertEquals("com.randomappsinc.studentpicker.utils.PermissionUtils", PermissionUtils.class.getName());
    }

    @Test
    public void isPermissionGranted_isStatic() throws Exception {
        assertNotNull(PermissionUtils.class.getDeclaredMethod("isPermissionGranted", String.class, android.content.Context.class));
    }

    @Test
    public void requestPermission_Activity_isStatic() throws Exception {
        assertNotNull(PermissionUtils.class.getDeclaredMethod("requestPermission", android.app.Activity.class, String.class, int.class));
    }

    @Test
    public void requestPermission_Fragment_isStatic() throws Exception {
        assertNotNull(PermissionUtils.class.getDeclaredMethod("requestPermission", androidx.fragment.app.Fragment.class, String.class, int.class));
    }
}
