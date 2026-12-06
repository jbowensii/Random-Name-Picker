package com.randomappsinc.studentpicker.views;

/**
 * Pure-Java presenter for bottom tab switching and selection state.
 */
public class BottomNavigationPresenter {

    public interface View {
        void selectTab(int tabId);
    }

    private final View view;
    private int currentTabId;

    public BottomNavigationPresenter(View view, int initialTabId) {
        this.view = view;
        this.currentTabId = initialTabId;
    }

    public int getCurrentTabId() {
        return currentTabId;
    }

    public boolean onTabClicked(int newTabId) {
        if (newTabId == currentTabId) {
            return false; // Already on this tab
        }
        currentTabId = newTabId;
        view.selectTab(newTabId);
        return true;
    }
}
