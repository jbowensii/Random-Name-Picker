package com.randomappsinc.studentpicker.settings;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class SettingsAdapterCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(SettingsAdapter.class);
    }

    @Test
    public void itemSelectionListener_interface_hasMethod() throws Exception {
        assertNotNull(SettingsAdapter.ItemSelectionListener.class.getDeclaredMethod("onItemClick", int.class));
    }
}
