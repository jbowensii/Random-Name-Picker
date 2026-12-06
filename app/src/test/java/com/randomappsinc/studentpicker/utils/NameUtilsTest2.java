package com.randomappsinc.studentpicker.utils;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class NameUtilsTest2 {

    @Test
    public void getPrefix_returnsNumberedPrefix() {
        assertEquals("1. ", NameUtils.getPrefix(0));
        assertEquals("2. ", NameUtils.getPrefix(1));
        assertEquals("10. ", NameUtils.getPrefix(9));
    }

    @Test
    public void createGroups_emptyList_returnsEmpty() {
        // Create a ListInfo with no names
        com.randomappsinc.studentpicker.models.ListInfo emptyInfo =
                new com.randomappsinc.studentpicker.models.ListInfo(
                        new java.util.HashMap<>(),
                        new java.util.ArrayList<>(),
                        0,
                        new java.util.ArrayList<>());
        List<List<String>> groups = NameUtils.createGroups(emptyInfo, 2, 3);
        assertNotNull(groups);
        assertTrue(groups.isEmpty());
    }

    @Test
    public void createGroups_zeroNamesPerGroup_returnsEmpty() {
        com.randomappsinc.studentpicker.models.ListInfo info =
                new com.randomappsinc.studentpicker.models.ListInfo(
                        new java.util.HashMap<>(),
                        new java.util.ArrayList<>(List.of("Alice", "Bob")),
                        2,
                        new java.util.ArrayList<>());
        List<List<String>> groups = NameUtils.createGroups(info, 0, 3);
        assertTrue(groups.isEmpty());
    }

    @Test
    public void createGroups_zeroGroups_returnsEmpty() {
        com.randomappsinc.studentpicker.models.ListInfo info =
                new com.randomappsinc.studentpicker.models.ListInfo(
                        new java.util.HashMap<>(),
                        new java.util.ArrayList<>(List.of("Alice", "Bob")),
                        2,
                        new java.util.ArrayList<>());
        List<List<String>> groups = NameUtils.createGroups(info, 2, 0);
        assertTrue(groups.isEmpty());
    }

    @Test
    public void getDisplayTextForName_amountOne_returnsJustName() {
        com.randomappsinc.studentpicker.models.NameDO nd = new com.randomappsinc.studentpicker.models.NameDO();
        nd.setName("Alice");
        nd.setAmount(1);
        assertEquals("Alice", NameUtils.getDisplayTextForName(nd));
    }

    @Test
    public void getDisplayTextForName_amountMoreThanOne_includesAmount() {
        com.randomappsinc.studentpicker.models.NameDO nd = new com.randomappsinc.studentpicker.models.NameDO();
        nd.setName("Bob");
        nd.setAmount(3);
        assertEquals("Bob (3)", NameUtils.getDisplayTextForName(nd));
    }
}
