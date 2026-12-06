package com.randomappsinc.studentpicker.listpage;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ListLandingPagePresenterTest {

    private static class FakeRepository implements ListLandingPagePresenter.ListRepository {
        boolean deleted = false;
        int deletedId = -1;

        @Override
        public void deleteList(int listId) {
            deleted = true;
            deletedId = listId;
        }
    }

    private static class FakeView implements ListLandingPagePresenter.View {
        boolean toastShown = false;
        boolean finished = false;

        @Override
        public void showListDeletedToast() {
            toastShown = true;
        }

        @Override
        public void finishActivity() {
            finished = true;
        }
    }

    private ListLandingPagePresenter presenter;
    private FakeRepository repository;
    private FakeView view;

    @Before
    public void setUp() {
        repository = new FakeRepository();
        view = new FakeView();
        presenter = new ListLandingPagePresenter(view, repository, 7);
    }

    @Test
    public void onDeleteListConfirmed_deletesAndFinishes() {
        presenter.onDeleteListConfirmed();
        assertTrue(repository.deleted);
        assertEquals(7, repository.deletedId);
        assertTrue(view.toastShown);
        assertTrue(view.finished);
    }
}
