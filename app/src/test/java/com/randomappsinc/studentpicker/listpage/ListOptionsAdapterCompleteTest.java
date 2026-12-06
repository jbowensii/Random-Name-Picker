package com.randomappsinc.studentpicker.listpage;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class ListOptionsAdapterCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(ListOptionsAdapter.class);
    }

    @Test
    public void listener_interface_hasMethod() throws Exception {
        assertNotNull(ListOptionsAdapter.ItemSelectionListener.class.getDeclaredMethod("onItemClick", int.class));
    }
}
