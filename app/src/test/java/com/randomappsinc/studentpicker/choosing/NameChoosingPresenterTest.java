package com.randomappsinc.studentpicker.choosing;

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

public class NameChoosingPresenterTest {

    private static class MockView implements NameChoosingPresenter.View {
        List<NameDO> lastChoices;
        String lastSpokenText;
        int lastCount = -1;
        Boolean lastEmptyState; // true = NO_NAMES, false = OUT_OF_NAMES
        boolean refreshAdapterCalled;
        boolean presentationModeOpened;

        @Override
        public void showChoices(List<NameDO> chosenNames) {
            this.lastChoices = chosenNames;
        }

        @Override
        public void speakNames(String textToSpeak) {
            this.lastSpokenText = textToSpeak;
        }

        @Override
        public void updateNamesCount(int count) {
            this.lastCount = count;
            this.lastEmptyState = null;
        }

        @Override
        public void showEmptyState(boolean isListEmpty) {
            this.lastEmptyState = isListEmpty;
            this.lastCount = -1;
        }

        @Override
        public void refreshAdapter() {
            this.refreshAdapterCalled = true;
        }

        @Override
        public void openPresentationMode() {
            this.presentationModeOpened = true;
        }
    }

    private MockView view;
    private ChoosingSettings settings;
    private ListInfo originalList;
    private ListInfo choosingState;
    private NameChoosingPresenter presenter;

    private ListInfo makeListInfo(String... names) {
        Map<String, NameDO> map = new HashMap<>();
        List<String> unique = new ArrayList<>();
        int count = 0;
        for (int i = 0; i < names.length; i++) {
            String name = names[i];
            map.put(name, new NameDO(i + 1, name, 1, ""));
            unique.add(name);
            count++;
        }
        return new ListInfo(map, unique, count, new ArrayList<NameDO>());
    }

    @Before
    public void setUp() {
        view = new MockView();
        settings = new ChoosingSettings();
        settings.setNumNamesToChoose(1);
        settings.setWithReplacement(false);

        originalList = makeListInfo("Alice", "Bob", "Charlie");
        choosingState = makeListInfo("Alice", "Bob", "Charlie");

        presenter = new NameChoosingPresenter(view, settings, originalList, choosingState);
    }

    @Test
    public void emptyState_whenNamesPresent_returnsNamesPresent() {
        assertEquals(NameChoosingPresenter.EmptyState.NAMES_PRESENT, presenter.getEmptyState());
        assertTrue(presenter.canChoose());
    }

    @Test
    public void emptyState_whenChoosingStateEmpty_butOriginalHadNames_returnsOutOfNames() {
        ListInfo emptyChoosing = makeListInfo();
        presenter.updateChoosingState(emptyChoosing);

        assertEquals(NameChoosingPresenter.EmptyState.OUT_OF_NAMES, presenter.getEmptyState());
        assertFalse(presenter.canChoose());
        assertEquals(Boolean.FALSE, view.lastEmptyState);
    }

    @Test
    public void emptyState_whenOriginalListEmpty_returnsNoNames() {
        ListInfo emptyOriginal = makeListInfo();
        ListInfo emptyChoosing = makeListInfo();
        NameChoosingPresenter p = new NameChoosingPresenter(view, settings, emptyOriginal, emptyChoosing);

        assertEquals(NameChoosingPresenter.EmptyState.NO_NAMES, p.getEmptyState());
        assertFalse(p.canChoose());

        p.updateView();
        assertEquals(Boolean.TRUE, view.lastEmptyState);
    }

    @Test
    public void updateView_whenNamesPresent_showsCount() {
        presenter.updateView();
        assertEquals(3, view.lastCount);
    }

    @Test
    public void onChooseClicked_withoutReplacement_reducesCountAndRefreshes() {
        settings.setWithReplacement(false);
        presenter.onChooseClicked();

        assertNotNull(view.lastChoices);
        assertEquals(1, view.lastChoices.size());
        assertTrue(view.refreshAdapterCalled);
        assertEquals(2, view.lastCount);
    }

    @Test
    public void onChooseClicked_withReplacement_doesNotReduceCount() {
        settings.setWithReplacement(true);
        presenter.onChooseClicked();

        assertNotNull(view.lastChoices);
        assertEquals(1, view.lastChoices.size());
        assertEquals(3, presenter.getChoosingStateListInfo().getNumInstances());
    }

    @Test
    public void onChooseClicked_whenEmpty_doesNothing() {
        presenter.updateChoosingState(makeListInfo());
        view.lastChoices = null;

        presenter.onChooseClicked();
        assertEquals(null, view.lastChoices);
    }

    @Test
    public void onChooseClicked_presentationModeEnabled_opensPresentation() {
        settings.setPresentationMode(true);
        presenter.onChooseClicked();

        assertTrue(view.presentationModeOpened);
        assertEquals(null, view.lastChoices);
    }

    @Test
    public void onResetConfirmed_restoresState() {
        // Choose all names until empty
        settings.setNumNamesToChoose(3);
        settings.setWithReplacement(false);
        presenter.onChooseClicked();
        assertEquals(0, presenter.getChoosingStateListInfo().getNumInstances());

        // Reset
        ListInfo fresh = makeListInfo("Alice", "Bob", "Charlie");
        presenter.onResetConfirmed(fresh);

        assertEquals(3, presenter.getChoosingStateListInfo().getNumInstances());
        assertEquals(3, view.lastCount);
    }

    @Test
    public void onNameRemoved_updatesView() {
        choosingState.removeAllInstancesOfName(0);
        presenter.onNameRemoved();

        assertEquals(2, view.lastCount);
    }

    @Test
    public void updateOriginalListInfo_updatesReference() {
        ListInfo updated = makeListInfo("David", "Eve");
        presenter.updateOriginalListInfo(updated);
        // Original has names, choosing state has names -> NAMES_PRESENT
        assertEquals(NameChoosingPresenter.EmptyState.NAMES_PRESENT, presenter.getEmptyState());
    }
}
