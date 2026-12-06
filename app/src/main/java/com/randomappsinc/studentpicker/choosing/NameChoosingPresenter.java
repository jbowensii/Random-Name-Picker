package com.randomappsinc.studentpicker.choosing;

import com.randomappsinc.studentpicker.models.ListInfo;
import com.randomappsinc.studentpicker.models.NameDO;

import java.util.List;

/**
 * Presenter for NameChoosingActivity.
 * Pure Java — contains all business logic for choosing, resetting, and view state decisions,
 * decoupling them from the Android Activity lifecycle.
 */
public class NameChoosingPresenter {

    public interface View {
        void showChoices(List<NameDO> chosenNames);
        void speakNames(String textToSpeak);
        void updateNamesCount(int count);
        void showEmptyState(boolean isListEmpty);
        void refreshAdapter();
        void openPresentationMode();
    }

    public enum EmptyState {
        NO_NAMES,      // The original list itself has no names
        OUT_OF_NAMES,   // The list had names, but all have been chosen (without replacement)
        NAMES_PRESENT  // Names are available to choose
    }

    private final View view;
    private final ChoosingSettings settings;
    private ListInfo choosingStateListInfo;
    private ListInfo originalListInfo;

    public NameChoosingPresenter(View view, ChoosingSettings settings,
                                 ListInfo originalListInfo, ListInfo choosingStateListInfo) {
        this.view = view;
        this.settings = settings;
        this.originalListInfo = originalListInfo;
        this.choosingStateListInfo = choosingStateListInfo;
    }

    public void updateOriginalListInfo(ListInfo originalListInfo) {
        this.originalListInfo = originalListInfo;
    }

    public void updateChoosingState(ListInfo choosingStateListInfo) {
        this.choosingStateListInfo = choosingStateListInfo;
        updateView();
    }

    public ListInfo getChoosingStateListInfo() {
        return choosingStateListInfo;
    }

    public EmptyState getEmptyState() {
        if (choosingStateListInfo != null && choosingStateListInfo.getNumInstances() > 0) {
            return EmptyState.NAMES_PRESENT;
        }
        if (originalListInfo == null || originalListInfo.getNumInstances() == 0) {
            return EmptyState.NO_NAMES;
        }
        return EmptyState.OUT_OF_NAMES;
    }

    public void updateView() {
        EmptyState state = getEmptyState();
        if (state == EmptyState.NAMES_PRESENT) {
            view.updateNamesCount(choosingStateListInfo.getNumInstances());
        } else {
            view.showEmptyState(state == EmptyState.NO_NAMES);
        }
    }

    public boolean canChoose() {
        return choosingStateListInfo.getNumNames() > 0;
    }

    public void onChooseClicked() {
        if (!canChoose()) {
            return;
        }

        if (settings.isPresentationModeEnabled()) {
            view.openPresentationMode();
            return;
        }

        List<NameDO> chosenNames = choosingStateListInfo.chooseNames(settings);
        if (!settings.getWithReplacement()) {
            view.refreshAdapter();
            updateView();
        }
        view.showChoices(chosenNames);
    }

    public void onResetConfirmed(ListInfo freshListInfo) {
        // Reset choosing state back to the original list
        this.choosingStateListInfo = freshListInfo;
        view.refreshAdapter();
        updateView();
    }

    public void onNameRemoved() {
        updateView();
    }
}
