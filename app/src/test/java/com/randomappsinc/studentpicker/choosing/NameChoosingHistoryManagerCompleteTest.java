package com.randomappsinc.studentpicker.choosing;

import org.junit.Test;

import java.lang.reflect.Method;

import static org.junit.Assert.assertNotNull;

public class NameChoosingHistoryManagerCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(NameChoosingHistoryManager.class);
    }

    @Test
    public void delegate_interface_hasMethod() throws Exception {
        Method m = NameChoosingHistoryManager.Delegate.class.getDeclaredMethod("getChoosingStateListInfo");
        assertNotNull(m);
    }

    @Test
    public void classHasMaybeShowNamesHistoryMethod() throws Exception {
        Method m = NameChoosingHistoryManager.class.getDeclaredMethod("maybeShowNamesHistory");
        assertNotNull(m);
    }
}
