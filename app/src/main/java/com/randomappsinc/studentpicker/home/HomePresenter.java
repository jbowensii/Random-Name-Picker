package com.randomappsinc.studentpicker.home;

import com.randomappsinc.studentpicker.database.DataSource;
import com.randomappsinc.studentpicker.models.ListDO;

import java.util.List;

/**
 * Pure-Java presenter for HomeActivity.
 * Manages list creation validation, sorting decisions, and navigation state.
 */
public class HomePresenter {

    public interface View {
        void showLists(List<ListDO> lists);
        void showListCreated(ListDO list);
        void showBlankListNameError();
        void navigateToEditing(int listId);
    }

    public interface ListRepository {
        List<ListDO> getAllLists();
        ListDO createList(String name);
        void deleteList(int listId);
    }

    private final View view;
    private final ListRepository repository;
    private int selectedPageId = -1;

    public HomePresenter(View view, ListRepository repository) {
        this.view = view;
        this.repository = repository;
    }

    public int getSelectedPageId() {
        return selectedPageId;
    }

    public void setSelectedPageId(int pageId) {
        this.selectedPageId = pageId;
    }

    public void loadLists() {
        List<ListDO> lists = repository.getAllLists();
        view.showLists(lists);
    }

    public void onCreateList(String rawName) {
        String name = rawName != null ? rawName.trim() : "";
        if (name.isEmpty()) {
            view.showBlankListNameError();
            return;
        }
        ListDO newList = repository.createList(name);
        view.showListCreated(newList);
    }

    public void onListSelected(int listId) {
        view.navigateToEditing(listId);
    }

    public void onDeleteList(int listId) {
        repository.deleteList(listId);
    }
}
