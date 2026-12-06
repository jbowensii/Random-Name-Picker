package com.randomappsinc.studentpicker.editing;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class RenameDialogCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(RenameDialog.class);
    }

    @Test
    public void listener_interface_hasMethod() throws Exception {
        assertNotNull(RenameDialog.Listener.class.getDeclaredMethod("onRenameSubmitted", int.class, String.class, String.class, int.class));
    }
}
