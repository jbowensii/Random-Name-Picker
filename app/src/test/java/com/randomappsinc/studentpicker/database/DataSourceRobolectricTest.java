package com.randomappsinc.studentpicker.database;

import android.content.ContentValues;

import com.randomappsinc.studentpicker.choosing.ChoosingSettings;
import com.randomappsinc.studentpicker.grouping.GroupMakingSettings;
import com.randomappsinc.studentpicker.init.MyApplication;
import com.randomappsinc.studentpicker.models.ListDO;
import com.randomappsinc.studentpicker.models.NameDO;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class DataSourceRobolectricTest {

    @Test
    public void constructor_createsInstance() {
        DataSource dataSource = new DataSource(RuntimeEnvironment.application);
        assertNotNull(dataSource);
    }

    @Test
    public void getListName_emptyDatabase_returnsEmptyString() {
        DataSource dataSource = new DataSource(RuntimeEnvironment.application);
        String name = dataSource.getListName(999);
        assertEquals("", name);
    }

    @Test
    public void getNumLists_emptyDatabase_returnsZero() {
        DataSource dataSource = new DataSource(RuntimeEnvironment.application);
        long count = dataSource.getNumLists();
        assertEquals(0, count);
    }

    @Test
    public void getNameLists_emptyDatabase_returnsEmptyList() {
        DataSource dataSource = new DataSource(RuntimeEnvironment.application);
        List<ListDO> lists = dataSource.getNameLists("");
        assertNotNull(lists);
        assertEquals(0, lists.size());
    }

    @Test
    public void addNameListAndGetListName_roundTrip() {
        DataSource dataSource = new DataSource(RuntimeEnvironment.application);
        ListDO listDO = dataSource.addNameList("Test List");
        assertNotNull(listDO);
        assertTrue(listDO.getId() > 0);

        // Retrieve the name
        String name = dataSource.getListName(listDO.getId());
        assertEquals("Test List", name);
    }

    @Test
    public void addNameList_incrementsNumLists() {
        DataSource dataSource = new DataSource(RuntimeEnvironment.application);
        long before = dataSource.getNumLists();

        dataSource.addNameList("Another List");

        long after = dataSource.getNumLists();
        assertEquals(before + 1, after);
    }

    @Test
    public void getListName_listExists_returnsCorrectName() {
        DataSource dataSource = new DataSource(RuntimeEnvironment.application);
        ListDO listDO = dataSource.addNameList("History Class");
        String name = dataSource.getListName(listDO.getId());
        assertEquals("History Class", name);
    }
}
