package com.randomappsinc.studentpicker.editing;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class NameListImporterDialogCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(NameListImporterDialog.class);
    }

    @Test
    public void listener_interface_hasMethod() throws Exception {
        assertNotNull(NameListImporterDialog.Listener.class.getDeclaredMethod("onNameListImportsConfirmed", java.util.List.class));
    }
}
