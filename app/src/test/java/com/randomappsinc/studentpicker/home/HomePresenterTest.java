package com.randomappsinc.studentpicker.home;

import com.randomappsinc.studentpicker.models.ListDO;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class HomePresenterTest {

    private static class FakeRepository implements HomePresenter.ListRepository {
        private final List<ListDO> lists = new ArrayList<>();

        @Override
        public List<ListDO> getAllLists() {
            return new ArrayList<>(lists);
        }

        @Override
        public ListDO createList(String name) {
            ListDO list = new ListDO(lists.size() + 1, name);
            lists.add(list);
            return list;
        }

        @Override
        public void deleteList(int listId) {
            lists.removeIf(l -> l.getId() == listId);
        }
    }

    private static class FakeView implements HomePresenter.View {
        List<ListDO> lastLists;
        ListDO lastCreated;
        boolean blankErrorShown;
        int lastNavigatedId = -1;

        @Override
        public void showLists(List<ListDO> lists) {
            lastLists = new ArrayList<>(lists);
        }

        @Override
        public void showListCreated(ListDO list) {
            lastCreated = list;
        }

        @Override
        public void showBlankListNameError() {
            blankErrorShown = true;
        }

        @Override
        public void navigateToEditing(int listId) {
            lastNavigatedId = listId;
        }
    }

    private FakeRepository repository;
    private FakeView view;
    private HomePresenter presenter;

    @Before
    public void setUp() {
        repository = new FakeRepository();
        view = new FakeView();
        presenter = new HomePresenter(view, repository);
    }

    @Test
    public void loadLists_populatesView() {
        repository.createList("List A");
        repository.createList("List B");
        presenter.loadLists();
        assertEquals(2, view.lastLists.size());
    }

    @Test
    public void onCreateList_withName_createsAndNotifies() {
        presenter.onCreateList("My List");
        assertEquals("My List", view.lastCreated.getName());
        assertFalse(view.blankErrorShown);
    }

    @Test
    public void onCreateList_blank_showsError() {
        presenter.onCreateList("   ");
        assertTrue(view.blankErrorShown);
        assertNull(view.lastCreated);
    }

    @Test
    public void onCreateList_null_showsError() {
        presenter.onCreateList(null);
        assertTrue(view.blankErrorShown);
    }

    @Test
    public void onListSelected_navigates() {
        presenter.onListSelected(42);
        assertEquals(42, view.lastNavigatedId);
    }

    @Test
    public void onDeleteList_removes() {
        ListDO toDelete = repository.createList("Delete Me");
        repository.createList("Keep Me");
        presenter.onDeleteList(toDelete.getId());
        List<ListDO> remaining = repository.getAllLists();
        assertEquals(1, remaining.size());
        assertEquals("Keep Me", remaining.get(0).getName());
    }
}
