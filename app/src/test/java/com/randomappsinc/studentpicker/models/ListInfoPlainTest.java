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

public class ListInfoPlainTest {

    @Test
    public void constructor_andGetters() {
        Map<String, NameDO> nameMap = new HashMap<>();
        nameMap.put("Alice", new NameDO(1, "Alice", 2, null));
        nameMap.put("Bob", new NameDO(2, "Bob", 1, null));

        List<String> uniqueNames = new ArrayList<>();
        uniqueNames.add("Alice");
        uniqueNames.add("Bob");

        ListInfo info = new ListInfo(nameMap, uniqueNames, 3, new ArrayList<>());

        assertEquals(nameMap, info.getNameMap());
        assertEquals(2, info.getNumNames());
        assertEquals(3, info.getNumInstances());
    }

    @Test
    public void getLongList_expandsByAmount() {
        Map<String, NameDO> nameMap = new HashMap<>();
        nameMap.put("Alice", new NameDO(1, "Alice", 3, null));
        nameMap.put("Bob", new NameDO(2, "Bob", 1, null));

        List<String> uniqueNames = new ArrayList<>();
        uniqueNames.add("Alice");
        uniqueNames.add("Bob");

        ListInfo info = new ListInfo(nameMap, uniqueNames, 4, new ArrayList<>());
        List<String> longList = info.getLongList();

        assertEquals(4, longList.size());
        assertTrue(longList.contains("Alice"));
        assertTrue(longList.contains("Bob"));
    }

    @Test
    public void getLongList_empty() {
        Map<String, NameDO> nameMap = new HashMap<>();
        List<String> uniqueNames = new ArrayList<>();

        ListInfo info = new ListInfo(nameMap, uniqueNames, 0, new ArrayList<>());
        List<String> longList = info.getLongList();

        assertEquals(0, longList.size());
    }

    @Test
    public void clearNameHistory() {
        Map<String, NameDO> nameMap = new HashMap<>();
        nameMap.put("Alice", new NameDO(1, "Alice", 1, null));

        List<String> uniqueNames = new ArrayList<>();
        uniqueNames.add("Alice");

        List<NameDO> history = new ArrayList<>();
        history.add(new NameDO(1, "Alice", 1, null));

        ListInfo info = new ListInfo(nameMap, uniqueNames, 1, history);
        assertEquals(1, info.getNameHistory().size());

        info.clearNameHistory();
        assertEquals(0, info.getNameHistory().size());
    }

    @Test
    public void removeAllInstancesOfName_removesEntirely() {
        Map<String, NameDO> nameMap = new HashMap<>();
        nameMap.put("Alice", new NameDO(1, "Alice", 2, null));

        List<String> uniqueNames = new ArrayList<>();
        uniqueNames.add("Alice");

        ListInfo info = new ListInfo(nameMap, uniqueNames, 2, new ArrayList<>());
        info.removeAllInstancesOfName(0);

        assertEquals(0, info.getNumNames());
        assertEquals(0, info.getNumInstances());
    }

    @Test
    public void chooseNamesLegacy_withReplacement_picksFromLongList() {
        Map<String, NameDO> nameMap = new HashMap<>();
        nameMap.put("Alice", new NameDO(1, "Alice", 5, null));
        nameMap.put("Bob", new NameDO(2, "Bob", 1, null));

        List<String> uniqueNames = new ArrayList<>();
        uniqueNames.add("Alice");
        uniqueNames.add("Bob");

        ListInfo info = new ListInfo(nameMap, uniqueNames, 6, new ArrayList<>());

        ChoosingSettings settings = new ChoosingSettings();
        settings.setNumNamesToChoose(1);
        settings.setWithReplacement(true);
        settings.setPreventDuplicates(false);

        List<String> chosen = info.chooseNamesLegacy(settings);
        assertEquals(1, chosen.size());
        assertTrue(chosen.get(0).equals("Alice") || chosen.get(0).equals("Bob"));
    }

    @Test
    public void chooseNamesLegacy_withoutReplacement_removesFromPool() {
        Map<String, NameDO> nameMap = new HashMap<>();
        nameMap.put("Alice", new NameDO(1, "Alice", 1, null));
        nameMap.put("Bob", new NameDO(2, "Bob", 1, null));

        List<String> uniqueNames = new ArrayList<>();
        uniqueNames.add("Alice");
        uniqueNames.add("Bob");

        ListInfo info = new ListInfo(nameMap, uniqueNames, 2, new ArrayList<>());

        ChoosingSettings settings = new ChoosingSettings();
        settings.setNumNamesToChoose(2);
        settings.setWithReplacement(false);
        settings.setPreventDuplicates(false);

        List<String> chosen = info.chooseNamesLegacy(settings);
        assertEquals(2, chosen.size());
    }

    @Test
    public void chooseNamesLegacy_preventDuplicates() {
        Map<String, NameDO> nameMap = new HashMap<>();
        nameMap.put("Alice", new NameDO(1, "Alice", 5, null));
        nameMap.put("Bob", new NameDO(2, "Bob", 5, null));

        List<String> uniqueNames = new ArrayList<>();
        uniqueNames.add("Alice");
        uniqueNames.add("Bob");

        ListInfo info = new ListInfo(nameMap, uniqueNames, 10, new ArrayList<>());

        ChoosingSettings settings = new ChoosingSettings();
        settings.setNumNamesToChoose(1);
        settings.setPreventDuplicates(true);

        List<String> chosen = info.chooseNamesLegacy(settings);
        assertEquals(1, chosen.size());
    }

    @Test
    public void chooseNames_returnsNameDO() {
        Map<String, NameDO> nameMap = new HashMap<>();
        NameDO alice = new NameDO(1, "Alice", 1, null);
        nameMap.put("Alice", alice);

        List<String> uniqueNames = new ArrayList<>();
        uniqueNames.add("Alice");

        ListInfo info = new ListInfo(nameMap, uniqueNames, 1, new ArrayList<>());

        ChoosingSettings settings = new ChoosingSettings();
        settings.setNumNamesToChoose(1);

        List<NameDO> chosen = info.chooseNames(settings);
        assertEquals(1, chosen.size());
        assertEquals("Alice", chosen.get(0).getName());
    }

    @Test
    public void getNameDO_byPosition() {
        Map<String, NameDO> nameMap = new HashMap<>();
        nameMap.put("Alice", new NameDO(1, "Alice", 1, null));
        nameMap.put("Bob", new NameDO(2, "Bob", 1, null));

        List<String> uniqueNames = new ArrayList<>();
        uniqueNames.add("Alice");
        uniqueNames.add("Bob");

        ListInfo info = new ListInfo(nameMap, uniqueNames, 2, new ArrayList<>());

        NameDO nameDO = info.getNameDO(0);
        assertNotNull(nameDO);
        assertEquals("Alice", nameDO.getName());
    }

    @Test
    public void getNameDO_byString() {
        Map<String, NameDO> nameMap = new HashMap<>();
        nameMap.put("Alice", new NameDO(1, "Alice", 1, null));

        List<String> uniqueNames = new ArrayList<>();
        uniqueNames.add("Alice");

        ListInfo info = new ListInfo(nameMap, uniqueNames, 1, new ArrayList<>());

        NameDO nameDO = info.getNameDO("Alice");
        assertNotNull(nameDO);
        assertEquals("Alice", nameDO.getName());

        NameDO missing = info.getNameDO("NotExists");
        assertNull(missing);
    }
}
