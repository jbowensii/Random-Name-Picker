package com.randomappsinc.studentpicker.views;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class BottomNavigationViewCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(BottomNavigationView.class);
    }

    @Test
    public void listener_interface_hasMethods() throws Exception {
        assertNotNull(BottomNavigationView.Listener.class.getDeclaredMethod("onNavItemSelected", int.class));
        assertNotNull(BottomNavigationView.Listener.class.getDeclaredMethod("onAddOptionsExpanded"));
        assertNotNull(BottomNavigationView.Listener.class.getDeclaredMethod("onAddOptionsContracted"));
    }
}
