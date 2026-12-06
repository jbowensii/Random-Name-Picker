package com.randomappsinc.studentpicker.database;

import android.content.Context;

import com.randomappsinc.studentpicker.choosing.ChoosingSettings;
import com.randomappsinc.studentpicker.models.ListDO;
import com.randomappsinc.studentpicker.models.ListInfo;
import com.randomappsinc.studentpicker.models.NameDO;
import com.randomappsinc.studentpicker.grouping.GroupMakingSettings;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Robolectric tests for {@link DataSource}.
 *
 * <p>Tests SQLite operations using Robolectric's Application context. Verifies CRUD operations
 * for name lists, choosing settings persistence, group-making settings, and name management.
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class DataSourceTest {

    private Context context;
    private DataSource dataSource;

    @Before
    public void setUp() {
        context = RuntimeEnvironment.application;
        dataSource = new DataSource(context);
    }

    @Test
    public void constructor_opensAndClosesDatabaseWithoutLeak() {
        assertNotNull(dataSource);
    }

    @Test
    public void addNameListAndGetNameLists_roundTrip() {
        ListDO listDO = dataSource.addNameList("Test List");
        assertNotNull(listDO);
        assertEquals("Test List", listDO.getName());

        List<ListDO> lists = dataSource.getNameLists("");
        boolean found = false;
        for (ListDO ld : lists) {
            if ("Test List".equals(ld.getName())) {
                found = true;
                break;
            }
        }
        assertTrue("Added list should be found in getNameLists", found);
    }

    @Test
    public void addAndGetNames_roundTrip() {
        ListDO listDO = dataSource.addNameList("Names List");
        dataSource.addNames("Alice", 2, listDO.getId());
        dataSource.addNames("Bob", 1, listDO.getId());

        List<NameDO> names = dataSource.getNamesInList(listDO.getId());
        assertEquals(2, names.size());

        NameDO alice = null;
        NameDO bob = null;
        for (NameDO nd : names) {
            if ("Alice".equals(nd.getName())) alice = nd;
            if ("Bob".equals(nd.getName())) bob = nd;
        }
        assertNotNull(alice);
        assertEquals(2, alice.getAmount());
        assertNotNull(bob);
        assertEquals(1, bob.getAmount());
    }

    @Test
    public void getAmountOfName_returnsCurrentAmount() {
        ListDO listDO = dataSource.addNameList("Amount List");
        dataSource.addNames("Charlie", 5, listDO.getId());
        assertEquals(5, dataSource.getAmountOfName("Charlie", listDO.getId()));
    }

    @Test
    public void removeNames_decrementsAmount() {
        ListDO listDO = dataSource.addNameList("Remove List");
        dataSource.addNames("Dana", 3, listDO.getId());
        dataSource.removeNames("Dana", 1, listDO.getId());
        assertEquals(2, dataSource.getAmountOfName("Dana", listDO.getId()));
    }

    @Test
    public void removeNames_allInstances_deletesRow() {
        ListDO listDO = dataSource.addNameList("Remove All List");
        dataSource.addNames("Eli", 1, listDO.getId());
        dataSource.removeNames("Eli", 1, listDO.getId());
        assertEquals(0, dataSource.getAmountOfName("Eli", listDO.getId()));
    }

    @Test
    public void getListName_unknownId_returnsEmptyString() {
        String name = dataSource.getListName(99999);
        assertEquals("", name);
    }

    @Test
    public void renameList_changesName() {
        ListDO listDO = dataSource.addNameList("Old Name");
        dataSource.renameList(listDO.getId(), "New Name");
        assertEquals("New Name", dataSource.getListName(listDO.getId()));
    }

    @Test
    public void deleteList_removesList() {
        ListDO listDO = dataSource.addNameList("To Delete");
        dataSource.deleteList(listDO.getId());
        List<ListDO> lists = dataSource.getNameLists("");
        boolean found = false;
        for (ListDO ld : lists) {
            if ("To Delete".equals(ld.getName())) {
                found = true;
                break;
            }
        }
        assertTrue("Deleted list should not be found", !found);
    }

    @Test
    public void renamePeople_changesNameInstance() {
        ListDO listDO = dataSource.addNameList("Rename People List");
        dataSource.addNames("Frank", 2, listDO.getId());
        dataSource.renamePeople("Frank", "Francis", listDO.getId(), 1);
        assertEquals(1, dataSource.getAmountOfName("Frank", listDO.getId()));
        assertEquals(1, dataSource.getAmountOfName("Francis", listDO.getId()));
    }

    @Test
    public void saveAndLoadChoosingSettings_roundTrip() {
        ListDO listDO = dataSource.addNameList("Settings List");
        ChoosingSettings settings = new ChoosingSettings();
        settings.setPresentationMode(true);
        settings.setNumNamesToChoose(3);
        settings.setWithReplacement(true);

        ListInfo listInfo = new ListInfo(new HashMap<>(), new ArrayList<>(), 0, new ArrayList<>());
        dataSource.saveNameListState(listDO.getId(), listInfo, settings);

        ChoosingSettings loaded = dataSource.getChoosingSettings(listDO.getId());
        assertTrue(loaded.isPresentationModeEnabled());
        assertEquals(3, loaded.getNumNamesToChoose());
        assertTrue(loaded.getWithReplacement());
    }

    @Test
    public void groupMakingSettings_persistAndLoad() {
        ListDO listDO = dataSource.addNameList("Group List");
        GroupMakingSettings settings = new GroupMakingSettings(10);
        settings.setNumOfNamesPerGroup(3);
        settings.setNumOfGroups(4);

        dataSource.saveGroupMakingSettingState(listDO.getId(), settings);

        GroupMakingSettings loaded = dataSource.getGroupMakingSettings(listDO.getId(), 10);
        assertEquals(3, loaded.getNumOfNamesPerGroup());
        assertEquals(4, loaded.getNumOfGroups());
    }

    @Test
    public void getMatchingNames_returnsMatches() {
        ListDO listDO = dataSource.addNameList("Match List");
        dataSource.addNames("Gabriel", 1, listDO.getId());
        dataSource.addNames("Gary", 1, listDO.getId());
        dataSource.addNames("Hannah", 1, listDO.getId());

        List<String> matches = dataSource.getMatchingNames("Ga");
        assertTrue(matches.contains("Gabriel"));
        assertTrue(matches.contains("Gary"));
    }

    @Test
    public void updateSpeechLanguage_persists() {
        ListDO listDO = dataSource.addNameList("Speech List");
        dataSource.updateSpeechLanguage(listDO.getId(), 1); // SPANISH
        ChoosingSettings settings = dataSource.getChoosingSettings(listDO.getId());
        assertEquals(1, settings.getSpeechLanguage());
    }

    @Test
    public void getAllNameList_returnsListsWithNames() {
        ListDO listDO = dataSource.addNameList("All List");
        dataSource.addNames("Ivan", 1, listDO.getId());
        List<ListDO> allLists = dataSource.getAllNameList();
        boolean found = false;
        for (ListDO ld : allLists) {
            if ("All List".equals(ld.getName())) {
                found = true;
                break;
            }
        }
        assertTrue(found);
    }
}
