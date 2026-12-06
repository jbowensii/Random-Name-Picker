package com.randomappsinc.studentpicker.editing;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class NameEditChoicesDialogCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(NameEditChoicesDialog.class);
    }

    @Test
    public void listener_interface_hasMethods() throws Exception {
        assertNotNull(NameEditChoicesDialog.Listener.class.getDeclaredMethod("onRenameChosen", com.randomappsinc.studentpicker.models.NameDO.class));
        assertNotNull(NameEditChoicesDialog.Listener.class.getDeclaredMethod("onDeleteChosen", com.randomappsinc.studentpicker.models.NameDO.class));
        assertNotNull(NameEditChoicesDialog.Listener.class.getDeclaredMethod("onDuplicationChosen", com.randomappsinc.studentpicker.models.NameDO.class));
    }
}
