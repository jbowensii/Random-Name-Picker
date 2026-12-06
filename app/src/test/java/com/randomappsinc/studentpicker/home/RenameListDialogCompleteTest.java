package com.randomappsinc.studentpicker.home;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class RenameListDialogCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(RenameListDialog.class);
    }

    @Test
    public void listener_interface_hasMethod() throws Exception {
        assertNotNull(RenameListDialog.Listener.class.getDeclaredMethod("onRenameListConfirmed", String.class));
    }
}
