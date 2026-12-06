package com.randomappsinc.studentpicker.home;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class CreateListDialogCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(CreateListDialog.class);
    }

    @Test
    public void listener_interface_hasMethod() throws Exception {
        assertNotNull(CreateListDialog.Listener.class.getDeclaredMethod("onCreateNewListConfirmed", String.class));
    }
}
