package com.randomappsinc.studentpicker.models;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

/**
 * Unit tests for {@link ListDO}.
 *
 * <p>Pure JVM test: ListDO is a plain data holder with no Android dependencies.
 */
public class ListDOSimpleTest {

    @Test
    public void defaultConstructor_createsEmptyObject() {
        ListDO listDO = new ListDO();
        assertNotNull(listDO);
        assertEquals(0, listDO.getId());
        assertNull(listDO.getName());
        assertNull(listDO.getNamesInList());
    }

    @Test
    public void idAndNameConstructor_setsFields() {
        ListDO listDO = new ListDO(42, "Period 3 Students");
        assertEquals(42, listDO.getId());
        assertEquals("Period 3 Students", listDO.getName());
        assertNull(listDO.getNamesInList());
    }

    @Test
    public void settersAndGetters_workCorrectly() {
        ListDO listDO = new ListDO();
        listDO.setId(7);
        listDO.setName("Science Fair");
        assertEquals(7, listDO.getId());
        assertEquals("Science Fair", listDO.getName());
    }

    @Test
    public void namesInList_canBeSetAndRetrieved() {
        ListDO listDO = new ListDO();
        NameDO alice = new NameDO();
        alice.setName("Alice");
        alice.setAmount(1);

        NameDO bob = new NameDO();
        bob.setName("Bob");
        bob.setAmount(2);

        java.util.List<NameDO> names = new java.util.ArrayList<>();
        names.add(alice);
        names.add(bob);
        listDO.setNamesInList(names);

        assertEquals(2, listDO.getNamesInList().size());
        assertEquals("Alice", listDO.getNamesInList().get(0).getName());
        assertEquals("Bob", listDO.getNamesInList().get(1).getName());
    }
}
