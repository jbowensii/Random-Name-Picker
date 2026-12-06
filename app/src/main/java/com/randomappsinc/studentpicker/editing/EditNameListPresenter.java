package com.randomappsinc.studentpicker.editing;

import com.randomappsinc.studentpicker.models.NameDO;

import java.util.ArrayList;
import java.util.List;

/**
 * Presenter for EditNameListActivity.
 * Pure Java — coordinates add, rename, delete, duplicate, and import operations
 * with validation and state management.
 */
public class EditNameListPresenter {

    public interface View {
        void showNameAdded(String name);
        void showBlankNameError();
        void showNameDeleted(String name, int amount);
        void showClonesUpdated(String name, int newTotal);
        void updateNamesList(List<NameDO> names);
        void clearInput();
    }

    public interface NameRepository {
        List<NameDO> getNamesInList(int listId);
        void addNames(String name, int amount, int listId);
        void removeNames(String name, int amount, int listId);
        void renamePeople(String oldName, String newName, int listId, int amount);
        int getAmountOfName(String name, int listId);
    }

    private final View view;
    private final NameRepository repository;
    private final int listId;
    private boolean listHasChanged = false;

    public EditNameListPresenter(View view, NameRepository repository, int listId) {
        this.view = view;
        this.repository = repository;
        this.listId = listId;
    }

    public boolean hasListChanged() {
        return listHasChanged;
    }

    public void setListHasChanged(boolean changed) {
        this.listHasChanged = changed;
    }

    public void addName(String rawName) {
        String name = rawName != null ? rawName.trim() : "";
        view.clearInput();
        if (name.isEmpty()) {
            view.showBlankNameError();
            return;
        }

        listHasChanged = true;
        repository.addNames(name, 1, listId);
        List<NameDO> names = repository.getNamesInList(listId);
        view.updateNamesList(names);
        view.showNameAdded(name);
    }

    public void onRenameSubmitted(int nameId, String previousName, String newName, int amountToRename) {
        if (newName == null || newName.trim().isEmpty() || previousName.equals(newName.trim())) {
            return;
        }
        listHasChanged = true;
        repository.renamePeople(previousName, newName.trim(), listId, amountToRename);
        List<NameDO> names = repository.getNamesInList(listId);
        view.updateNamesList(names);
    }

    public void onDeletionSubmitted(String name, int amountToDelete) {
        if (amountToDelete <= 0) {
            return;
        }
        listHasChanged = true;
        repository.removeNames(name, amountToDelete, listId);
        List<NameDO> names = repository.getNamesInList(listId);
        view.updateNamesList(names);
        view.showNameDeleted(name, amountToDelete);
    }

    public void onDuplicationSubmitted(String name, int newTotalAmount) {
        if (newTotalAmount < 0) {
            return;
        }
        listHasChanged = true;
        int currentAmount = repository.getAmountOfName(name, listId);
        int delta = newTotalAmount - currentAmount;
        if (delta > 0) {
            repository.addNames(name, delta, listId);
        } else if (delta < 0) {
            repository.removeNames(name, -delta, listId);
        }
        List<NameDO> names = repository.getNamesInList(listId);
        view.updateNamesList(names);
        view.showClonesUpdated(name, newTotalAmount);
    }

    public void loadInitialNames() {
        List<NameDO> names = repository.getNamesInList(listId);
        view.updateNamesList(names);
    }
}
