package com.randomappsinc.studentpicker.models;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class ListDOPlainTest {

    @Test
    public void defaultConstructor() {
        ListDO list = new ListDO();
        assertEquals(0, list.getId());
        assertNull(list.getName());
        assertNull(list.getNamesInList());
    }

    @Test
    public void allArgsConstructor() {
        ListDO list = new ListDO(1, "Alpha List");
        assertEquals(1, list.getId());
        assertEquals("Alpha List", list.getName());
    }

    @Test
    public void setters() {
        ListDO list = new ListDO();
        list.setId(2);
        list.setName("Beta List");
        List<NameDO> names = new ArrayList<>();
        names.add(new NameDO(1, "Alice", 1, null));
        list.setNamesInList(names);
        assertEquals(2, list.getId());
        assertEquals("Beta List", list.getName());
        assertEquals(1, list.getNamesInList().size());
    }
}
