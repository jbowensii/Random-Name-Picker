package com.randomappsinc.studentpicker.models;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class ListDOCompleteTest {

    @Test
    public void defaultConstructor() {
        ListDO ld = new ListDO();
        assertNotNull(ld);
        assertEquals(0, ld.getId());
        assertNull(ld.getName());
        assertNull(ld.getNamesInList());
    }

    @Test
    public void idNameConstructor() {
        ListDO ld = new ListDO(7, "Period 3");
        assertEquals(7, ld.getId());
        assertEquals("Period 3", ld.getName());
    }

    @Test
    public void settersAndGetters() {
        ListDO ld = new ListDO();
        ld.setId(99);
        ld.setName("New List");
        assertEquals(99, ld.getId());
        assertEquals("New List", ld.getName());
    }
}
