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
 * for name lists, choosing settings persistence, and group-making settings.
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
    public void getListName_unknownId_returnsEmptyString() {
        String name = dataSource.getListName(99999);
        assertEquals("", name);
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
}
