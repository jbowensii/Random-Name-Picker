package com.randomappsinc.studentpicker.editing;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class EditNameListAdapterCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(EditNameListAdapter.class);
    }

    @Test
    public void listener_interface_hasMethods() throws Exception {
        assertNotNull(EditNameListAdapter.Listener.class.getDeclaredMethod("showNameOptions", com.randomappsinc.studentpicker.models.NameDO.class));
        assertNotNull(EditNameListAdapter.Listener.class.getDeclaredMethod("showPhotoOptions", com.randomappsinc.studentpicker.models.NameDO.class));
    }
}
