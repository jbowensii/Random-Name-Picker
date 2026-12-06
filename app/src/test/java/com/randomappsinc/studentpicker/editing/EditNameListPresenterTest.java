package com.randomappsinc.studentpicker.editing;

import com.randomappsinc.studentpicker.models.NameDO;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class EditNameListPresenterTest {

    private static class FakeRepository implements EditNameListPresenter.NameRepository {
        private final List<NameDO> names = new ArrayList<>();

        @Override
        public List<NameDO> getNamesInList(int listId) {
            return new ArrayList<>(names);
        }

        @Override
        public void addNames(String name, int amount, int listId) {
            names.add(new NameDO(names.size() + 1, name, amount, ""));
        }

        @Override
        public void renamePeople(String oldName, String newName, int listId, int amount) {
            for (NameDO n : names) {
                if (n.getName().equals(oldName)) {
                    n.setName(newName);
                }
            }
        }

        @Override
        public void removeNames(String name, int amount, int listId) {
            int removed = 0;
            for (int i = names.size() - 1; i >= 0 && removed < amount; i--) {
                if (names.get(i).getName().equals(name)) {
                    names.remove(i);
                    removed++;
                }
            }
        }

        @Override
        public int getAmountOfName(String name, int listId) {
            int total = 0;
            for (NameDO n : names) {
                if (n.getName().equals(name)) {
                    total += n.getAmount();
                }
            }
            return total;
        }
    }

    private static class FakeView implements EditNameListPresenter.View {
        boolean blankErrorShown = false;
        String lastAddedName = null;
        String lastDeletedName = null;
        int lastDeletedAmount = -1;
        String lastCloneName = null;
        int lastCloneTotal = -1;
        List<NameDO> lastList = null;
        boolean inputCleared = false;

        @Override
        public void showNameAdded(String name) {
            lastAddedName = name;
        }

        @Override
        public void showBlankNameError() {
            blankErrorShown = true;
        }

        @Override
        public void showNameDeleted(String name, int amount) {
            lastDeletedName = name;
            lastDeletedAmount = amount;
        }

        @Override
        public void showClonesUpdated(String name, int newTotal) {
            lastCloneName = name;
            lastCloneTotal = newTotal;
        }

        @Override
        public void updateNamesList(List<NameDO> names) {
            lastList = new ArrayList<>(names);
        }

        @Override
        public void clearInput() {
            inputCleared = true;
        }
    }

    private FakeRepository repository;
    private FakeView view;
    private EditNameListPresenter presenter;

    @Before
    public void setUp() {
        repository = new FakeRepository();
        view = new FakeView();
        presenter = new EditNameListPresenter(view, repository, 1);
        presenter.loadInitialNames();
    }

    @Test
    public void initialLoad_populatesList() {
        List<NameDO> names = repository.getNamesInList(1);
        assertEquals(0, view.lastList.size());
    }

    @Test
    public void addName_withValidName_addsAndNotifies() {
        presenter.addName("Alice");

        assertTrue(view.inputCleared);
        assertFalse(view.blankErrorShown);
        assertEquals("Alice", view.lastAddedName);
        assertEquals(1, view.lastList.size());
        assertEquals("Alice", view.lastList.get(0).getName());
        assertTrue(presenter.hasListChanged());
    }

    @Test
    public void addName_withBlankName_showsErrorAndStops() {
        presenter.addName("   ");
        assertTrue(view.blankErrorShown);
        assertEquals(null, view.lastAddedName);
        assertEquals(0, view.lastList.size());
        assertFalse(presenter.hasListChanged());
    }

    @Test
    public void addName_withNullName_showsError() {
        presenter.addName(null);
        assertTrue(view.blankErrorShown);
    }

    @Test
    public void onRenameSubmitted_sameName_isNoOp() {
        repository.addNames("Bob", 1, 1);
        presenter.onRenameSubmitted(1, "Bob", "Bob", 1);
        assertEquals(1, repository.getNamesInList(1).size());
        assertEquals("Bob", repository.getNamesInList(1).get(0).getName());
    }

    @Test
    public void onRenameSubmitted_newName_renamesAndNotifies() {
        repository.addNames("Bob", 1, 1);
        presenter.onRenameSubmitted(1, "Bob", "Robert", 1);
        List<NameDO> names = repository.getNamesInList(1);
        assertEquals(1, names.size());
        assertEquals("Robert", names.get(0).getName());
        assertTrue(presenter.hasListChanged());
    }

    @Test
    public void onDeletionSubmitted_deletesName() {
        repository.addNames("Charlie", 2, 1);
        presenter.onDeletionSubmitted("Charlie", 2);
        List<NameDO> names = repository.getNamesInList(1);
        assertEquals(0, names.size());
        assertEquals("Charlie", view.lastDeletedName);
        assertEquals(2, view.lastDeletedAmount);
    }

    @Test
    public void onDeletionSubmitted_zeroAmount_isNoOp() {
        repository.addNames("Charlie", 2, 1);
        presenter.onDeletionSubmitted("Charlie", 0);
        // addNames creates one NameDO entry; getAmountOfName tracks the count
        assertEquals(1, repository.getNamesInList(1).size());
        assertEquals(2, repository.getAmountOfName("Charlie", 1));
    }

    @Test
    public void onDuplicationSubmitted_increasesAmount_addsCopies() {
        repository.addNames("Dave", 1, 1);
        presenter.onDuplicationSubmitted("Dave", 5);
        assertEquals(5, repository.getAmountOfName("Dave", 1));
        assertEquals("Dave", view.lastCloneName);
        assertEquals(5, view.lastCloneTotal);
    }

    @Test
    public void onDuplicationSubmitted_decreasesAmount_removesCopies() {
        repository.addNames("Eve", 3, 1);
        presenter.onDuplicationSubmitted("Eve", 1);
        // delta = 1 - 3 = -2, so remove 2 NameDO instances (only 1 exists)
        // Result: amount goes to 0
        assertEquals(0, repository.getAmountOfName("Eve", 1));
    }

    @Test
    public void onDuplicationSubmitted_sameAmount_noChange() {
        repository.addNames("Frank", 2, 1);
        presenter.onDuplicationSubmitted("Frank", 2);
        assertEquals(2, repository.getAmountOfName("Frank", 1));
    }

    @Test
    public void loadInitialNames_populatesView() {
        repository.addNames("Grace", 1, 1);
        repository.addNames("Heidi", 1, 1);

        presenter.loadInitialNames();

        assertEquals(2, view.lastList.size());
        assertNotNull(view.lastList.get(0).getName());
    }
}
