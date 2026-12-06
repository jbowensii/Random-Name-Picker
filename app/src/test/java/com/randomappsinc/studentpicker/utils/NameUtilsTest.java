package com.randomappsinc.studentpicker.utils;

import com.randomappsinc.studentpicker.choosing.ChoosingSettings;
import com.randomappsinc.studentpicker.models.ListInfo;
import com.randomappsinc.studentpicker.models.NameDO;

import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * Unit tests for {@link NameUtils} group creation.
 *
 * <p>Pure JVM tests: build ListInfo objects in memory and verify that createGroups() and
 * createGroupsWithPhotos() divide names correctly without Android framework classes.
 */
public class NameUtilsTest {

    private NameDO nameDO(String name, int amount) {
        NameDO nd = new NameDO();
        nd.setName(name);
        nd.setAmount(amount);
        return nd;
    }

    private ListInfo listInfo(String... names) {
        Map<String, NameDO> nameMap = new HashMap<>();
        List<String> uniqueNames = new ArrayList<>();
        int total = 0;
        for (String n : names) {
            NameDO nd = nameDO(n, 1);
            nameMap.put(n, nd);
            uniqueNames.add(n);
            total += 1;
        }
        return new ListInfo(nameMap, uniqueNames, total, new ArrayList<>());
    }

    @Test
    public void createGroups_returnsEmptyWhenNoGroups() {
        ListInfo info = listInfo("Alice", "Bob", "Charlie");
        List<List<String>> groups = NameUtils.createGroups(info, 2, 0);
        assertNotNull(groups);
        assertTrue(groups.isEmpty());
    }

    @Test
    public void createGroups_returnsEmptyWhenNoNamesPerGroup() {
        ListInfo info = listInfo("Alice", "Bob", "Charlie");
        List<List<String>> groups = NameUtils.createGroups(info, 0, 3);
        assertNotNull(groups);
        assertTrue(groups.isEmpty());
    }

    @Test
    public void createGroups_distributesNamesRoundRobin() {
        ListInfo info = listInfo("Alice", "Bob", "Charlie", "Dana", "Eli", "Frank");
        List<List<String>> groups = NameUtils.createGroups(info, 2, 3);

        // 6 names, 3 groups, 2 per group → 3 groups of 2
        assertEquals(3, groups.size());
        for (List<String> g : groups) {
            assertEquals(2, g.size());
        }
    }

    @Test
    public void createGroups_fewerNamesThanGroups() {
        ListInfo info = listInfo("Alice", "Bob");
        List<List<String>> groups = NameUtils.createGroups(info, 1, 5);
        // Only 2 names → at most 2 non-empty groups
        assertEquals(2, groups.size());
        assertEquals(1, groups.get(0).size());
        assertEquals(1, groups.get(1).size());
    }

    @Test
    public void createGroupsWithPhotos_returnsEmptyWhenNoGroups() {
        ListInfo info = listInfo("Alice", "Bob", "Charlie");
        List<List<NameDO>> groups = NameUtils.createGroupsWithPhotos(info, 2, 0);
        assertNotNull(groups);
        assertTrue(groups.isEmpty());
    }

    @Test
    public void createGroupsWithPhotos_distributesNameDOs() {
        ListInfo info = listInfo("Alice", "Bob", "Charlie", "Dana");
        List<List<NameDO>> groups = NameUtils.createGroupsWithPhotos(info, 2, 2);

        assertEquals(2, groups.size());
        assertEquals(2, groups.get(0).size());
        assertEquals(2, groups.get(1).size());
        // All elements should be NameDO instances (not strings)
        for (List<NameDO> g : groups) {
            for (NameDO nd : g) {
                assertNotNull(nd.getName());
            }
        }
    }

    @Test
    public void createGroupsWithPhotos_respectsAmounts() {
        Map<String, NameDO> nameMap = new HashMap<>();
        NameDO alice = nameDO("Alice", 3);
        NameDO bob = nameDO("Bob", 1);
        nameMap.put("Alice", alice);
        nameMap.put("Bob", bob);
        List<String> uniqueNames = new ArrayList<>();
        uniqueNames.add("Alice");
        uniqueNames.add("Bob");
        ListInfo info = new ListInfo(nameMap, uniqueNames, 4, new ArrayList<>());

        List<List<NameDO>> groups = NameUtils.createGroupsWithPhotos(info, 2, 2);
        // 4 expanded names, 2 groups, 2 per group
        assertEquals(2, groups.size());
        int totalInGroups = 0;
        for (List<NameDO> g : groups) {
            totalInGroups += g.size();
        }
        assertEquals(4, totalInGroups);
    }

    @Test
    public void createGroups_weightedByAmount() {
        Map<String, NameDO> nameMap = new HashMap<>();
        nameMap.put("Alice", nameDO("Alice", 3));
        nameMap.put("Bob", nameDO("Bob", 1));
        List<String> uniqueNames = new ArrayList<>();
        uniqueNames.add("Alice");
        uniqueNames.add("Bob");
        ListInfo info = new ListInfo(nameMap, uniqueNames, 4, new ArrayList<>());

        List<List<String>> groups = NameUtils.createGroups(info, 2, 2);
        assertEquals(2, groups.size());
        int total = 0;
        for (List<String> g : groups) {
            total += g.size();
        }
        assertEquals(4, total);
    }
}
