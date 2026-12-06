package com.randomappsinc.studentpicker.grouping;

import com.randomappsinc.studentpicker.models.ListInfo;
import com.randomappsinc.studentpicker.models.NameDO;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class GroupMakingPresenterTest {

    private static class FakeGroupMaker implements GroupMakingPresenter.GroupMaker {
        @Override
        public List<List<NameDO>> createGroups(ListInfo listInfo,
                                               int namesPerGroup, int numGroups) {
            List<List<NameDO>> result = new ArrayList<>();
            for (int i = 0; i < numGroups; i++) {
                List<NameDO> group = new ArrayList<>();
                group.add(new NameDO(i + 1, "Member " + i, 1, ""));
                result.add(group);
            }
            return result;
        }
    }

    private static class FakeView implements GroupMakingPresenter.View {
        List<List<NameDO>> lastGroups;
        boolean emptyShown;
        boolean groupsShown;

        @Override
        public void showGroups(List<List<NameDO>> groups) {
            lastGroups = groups;
            groupsShown = true;
        }

        @Override
        public void showEmptyState(boolean show) {
            emptyShown = show;
        }
    }

    private ListInfo listInfo;
    private FakeGroupMaker maker;
    private FakeView view;
    private GroupMakingPresenter presenter;

    private ListInfo makeListInfo(String... names) {
        Map<String, NameDO> map = new HashMap<>();
        List<String> unique = new ArrayList<>();
        int count = 0;
        for (int i = 0; i < names.length; i++) {
            map.put(names[i], new NameDO(i + 1, names[i], 1, ""));
            unique.add(names[i]);
            count++;
        }
        return new ListInfo(map, unique, count, new ArrayList<NameDO>());
    }

    @Before
    public void setUp() {
        listInfo = makeListInfo("Alice", "Bob", "Charlie", "Dave");
        maker = new FakeGroupMaker();
        view = new FakeView();
        presenter = new GroupMakingPresenter(view, maker, listInfo, 2, 2);
    }

    @Test
    public void canMakeGroups_whenNamesPresent_returnsTrue() {
        assertTrue(presenter.canMakeGroups());
    }

    @Test
    public void canMakeGroups_whenNoNames_returnsFalse() {
        ListInfo empty = makeListInfo();
        GroupMakingPresenter p = new GroupMakingPresenter(view, maker, empty, 2, 2);
        assertFalse(p.canMakeGroups());
    }

    @Test
    public void makeGroups_withNames_showsGroupsAndHidesEmpty() {
        presenter.makeGroups();
        assertNotNull(view.lastGroups);
        assertEquals(2, view.lastGroups.size());
        assertFalse(view.emptyShown);
    }

    @Test
    public void makeGroups_withoutNames_showsEmptyAndNoGroups() {
        ListInfo empty = makeListInfo();
        GroupMakingPresenter p = new GroupMakingPresenter(view, maker, empty, 2, 2);
        p.makeGroups();
        assertEquals(null, view.lastGroups);
        assertTrue(view.emptyShown);
    }

    @Test
    public void updateSettings_changesParams() {
        presenter.updateSettings(5, 3);
        assertEquals(5, presenter.getNumNamesPerGroup());
        assertEquals(3, presenter.getNumGroups());
    }
}
