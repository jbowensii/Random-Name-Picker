package com.randomappsinc.studentpicker.models;

import com.randomappsinc.studentpicker.choosing.ChoosingSettings;

import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * Unit tests for {@link ListInfo}.
 *
 * <p>Pure JVM tests: ListInfo uses only Java collections and RandomUtils (pure JVM).
 * Verifies choosing logic, weighted distribution, history tracking, and removal behavior.
 */
public class ListInfoTest {

    private NameDO nameDO(String name, int amount) {
        NameDO nd = new NameDO();
        nd.setName(name);
        nd.setAmount(amount);
        return nd;
    }

    private ListInfo listInfo(String... namesWithAmount) {
        // namesWithAmount is alternating name, amount pairs
        Map<String, NameDO> nameMap = new HashMap<>();
        List<String> uniqueNames = new ArrayList<>();
        int total = 0;
        for (int i = 0; i < namesWithAmount.length; i += 2) {
            String name = namesWithAmount[i];
            int amount = Integer.parseInt(namesWithAmount[i + 1]);
            NameDO nd = nameDO(name, amount);
            nameMap.put(name, nd);
            uniqueNames.add(name);
            total += amount;
        }
        return new ListInfo(nameMap, uniqueNames, total, new ArrayList<>());
    }

    @Test
    public void getLongList_expandsByAmount() {
        ListInfo info = listInfo("Alice", "2", "Bob", "1");
        List<String> longList = info.getLongList();
        assertEquals(3, longList.size());
        assertTrue(longList.contains("Alice"));
        // Alice appears twice
        int aliceCount = 0;
        for (String n : longList) {
            if ("Alice".equals(n)) aliceCount++;
        }
        assertEquals(2, aliceCount);
    }

    @Test
    public void getNumInstances_returnsSumOfAmounts() {
        ListInfo info = listInfo("Alice", "3", "Bob", "2", "Charlie", "1");
        assertEquals(6, info.getNumInstances());
    }

    @Test
    public void getNumNames_returnsUniqueCount() {
        ListInfo info = listInfo("Alice", "3", "Bob", "2");
        assertEquals(2, info.getNumNames());
    }

    @Test
    public void chooseNames_preventDuplicates_picksFromUniqueOnly() {
        ListInfo info = listInfo("Alice", "5", "Bob", "5");
        ChoosingSettings settings = new ChoosingSettings();
        settings.setPreventDuplicates(true);
        settings.setNumNamesToChoose(2);
        List<NameDO> chosen = info.chooseNames(settings);
        assertEquals(2, chosen.size());
        // Each name should appear at most once
        boolean alice = false, bob = false;
        for (NameDO nd : chosen) {
            if ("Alice".equals(nd.getName())) alice = true;
            if ("Bob".equals(nd.getName())) bob = true;
        }
        assertTrue(alice);
        assertTrue(bob);
    }

    @Test
    public void chooseNames_withReplacement_doesNotRemoveFromPool() {
        ListInfo info = listInfo("Alice", "1", "Bob", "1");
        ChoosingSettings settings = new ChoosingSettings();
        settings.setPreventDuplicates(false);
        settings.setWithReplacement(true);
        settings.setNumNamesToChoose(2);
        List<NameDO> chosen = info.chooseNames(settings);
        assertEquals(2, chosen.size());
        // Without replacement, pool would be empty after 2 picks. With replacement, still 2 instances
        assertEquals(2, info.getNumInstances());
    }

    @Test
    public void chooseNames_withoutReplacement_removesFromPool() {
        ListInfo info = listInfo("Alice", "1", "Bob", "1");
        ChoosingSettings settings = new ChoosingSettings();
        settings.setPreventDuplicates(false);
        settings.setWithReplacement(false);
        settings.setNumNamesToChoose(2);
        info.chooseNames(settings);
        assertEquals(0, info.getNumInstances());
    }

    @Test
    public void chooseNames_clampsToAvailableNames() {
        ListInfo info = listInfo("Alice", "1");
        ChoosingSettings settings = new ChoosingSettings();
        settings.setNumNamesToChoose(10);
        List<NameDO> chosen = info.chooseNames(settings);
        assertEquals(1, chosen.size());
    }

    @Test
    public void addToHistory_andClearHistory() {
        ListInfo info = listInfo("Alice", "1", "Bob", "1");
        NameDO alice = nameDO("Alice", 1);
        info.getNameHistory().add(alice);
        assertEquals(1, info.getNameHistory().size());
        info.clearNameHistory();
        assertTrue(info.getNameHistory().isEmpty());
    }

    @Test
    public void removeAllInstancesOfName_removesCompletely() {
        ListInfo info = listInfo("Alice", "3", "Bob", "1");
        info.removeAllInstancesOfName(0); // Alice at position 0
        assertEquals(1, info.getNumInstances());
        assertEquals(1, info.getNumNames());
    }

    @Test
    public void getNameDO_byName_returnsCorrectObject() {
        ListInfo info = listInfo("Alice", "1");
        NameDO nd = info.getNameDO("Alice");
        assertNotNull(nd);
        assertEquals("Alice", nd.getName());
    }

    @Test
    public void getNameDO_byPosition_returnsCorrectObject() {
        ListInfo info = listInfo("Alice", "1", "Bob", "2");
        NameDO nd = info.getNameDO(1);
        assertNotNull(nd);
        assertEquals("Bob", nd.getName());
    }
}
