package com.randomappsinc.studentpicker.home;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class DeleteListDialogCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(DeleteListDialog.class);
    }

    @Test
    public void listener_interface_hasMethod() throws Exception {
        assertNotNull(DeleteListDialog.Listener.class.getDeclaredMethod("onDeleteListConfirmed"));
    }
}
