package com.randomappsinc.studentpicker.listpage;

import com.randomappsinc.studentpicker.database.DataSource;

/**
 * Pure-Java presenter for ListLandingPageActivity.
 * Handles delete-list confirmation flow and finish decisions.
 */
public class ListLandingPagePresenter {

    public interface View {
        void showListDeletedToast();
        void finishActivity();
    }

    public interface ListRepository {
        void deleteList(int listId);
    }

    private final View view;
    private final ListRepository repository;
    private final int listId;

    public ListLandingPagePresenter(View view, ListRepository repository, int listId) {
        this.view = view;
        this.repository = repository;
        this.listId = listId;
    }

    public void onDeleteListConfirmed() {
        repository.deleteList(listId);
        view.showListDeletedToast();
        view.finishActivity();
    }
}
