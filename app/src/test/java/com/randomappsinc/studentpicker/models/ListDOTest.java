package com.randomappsinc.studentpicker.models;

import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class ListDOTest {

    @Test
    public void defaultConstructor_setsDefaults() {
        ListDO listDO = new ListDO();
        assertEquals(0, listDO.getId());
        assertNull(listDO.getName());
        assertNull(listDO.getNamesInList());
    }

    @Test
    public void idConstructor_setsIdAndName() {
        ListDO listDO = new ListDO(42, "Period 3");
        assertEquals(42, listDO.getId());
        assertEquals("Period 3", listDO.getName());
        assertNull(listDO.getNamesInList());
    }

    @Test
    public void setName_updatesName() {
        ListDO listDO = new ListDO(1, "Old");
        listDO.setName("New");
        assertEquals("New", listDO.getName());
    }

    @Test
    public void setNamesInList_updatesNames() {
        ListDO listDO = new ListDO(1, "List");
        List<NameDO> names = new ArrayList<>();
        names.add(new NameDO(1, "Alice", 1, null));
        listDO.setNamesInList(names);
        assertEquals(1, listDO.getNamesInList().size());
        assertEquals("Alice", listDO.getNamesInList().get(0).getName());
    }
}
