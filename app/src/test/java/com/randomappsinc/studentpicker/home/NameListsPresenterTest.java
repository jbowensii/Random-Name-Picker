package com.randomappsinc.studentpicker.home;

import com.randomappsinc.studentpicker.models.ListDO;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class NameListsPresenterTest {

    private static class FakeView implements NameListsPresenter.View {
        List<ListDO> lastLists = new ArrayList<>();
        boolean emptyShown = false;

        @Override
        public void showLists(List<ListDO> lists) {
            lastLists = new ArrayList<>(lists);
        }

        @Override
        public void showEmptyState(boolean empty) {
            emptyShown = empty;
        }
    }

    @Test
    public void loadLists_sortsByNameCaseInsensitive() {
        FakeView view = new FakeView();
        NameListsPresenter p = new NameListsPresenter(view);

        List<ListDO> lists = new ArrayList<>();
        lists.add(new ListDO(1, "Zebra List"));
        lists.add(new ListDO(2, "alpha list"));
        lists.add(new ListDO(3, "Beta list"));

        p.loadLists(lists);

        assertEquals(3, view.lastLists.size());
        assertEquals("alpha list", view.lastLists.get(0).getName());
        assertEquals("Beta list", view.lastLists.get(1).getName());
        assertEquals("Zebra List", view.lastLists.get(2).getName());
    }

    @Test
    public void loadLists_empty_showsEmptyState() {
        FakeView view = new FakeView();
        NameListsPresenter p = new NameListsPresenter(view);
        p.loadLists(new ArrayList<>());

        assertTrue(view.emptyShown);
        assertTrue(view.lastLists.isEmpty());
    }

    @Test
    public void refresh_resortsAndUpdates() {
        FakeView view = new FakeView();
        NameListsPresenter p = new NameListsPresenter(view);

        p.loadLists(java.util.Arrays.asList(
                new ListDO(1, "c"), new ListDO(2, "a")));

        p.refresh();

        assertEquals(2, view.lastLists.size());
        assertEquals("a", view.lastLists.get(0).getName());
        assertEquals("c", view.lastLists.get(1).getName());
    }
}
