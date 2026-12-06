package com.randomappsinc.studentpicker.views;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

public class BottomNavigationPresenterTest {

    private static class FakeView implements BottomNavigationPresenter.View {
        int selectedTab = -1;
        @Override
        public void selectTab(int tabId) { this.selectedTab = tabId; }
    }

    @Test
    public void onTabClicked_differentTab_switchesAndNotifies() {
        FakeView view = new FakeView();
        BottomNavigationPresenter presenter = new BottomNavigationPresenter(view, 1);

        boolean switched = presenter.onTabClicked(2);
        assertTrue(switched);
        assertEquals(2, presenter.getCurrentTabId());
        assertEquals(2, view.selectedTab);
    }

    @Test
    public void onTabClicked_sameTab_noOp() {
        FakeView view = new FakeView();
        BottomNavigationPresenter presenter = new BottomNavigationPresenter(view, 1);

        boolean switched = presenter.onTabClicked(1);
        assertFalse(switched);
        assertEquals(1, presenter.getCurrentTabId());
        assertEquals(-1, view.selectedTab);
    }
}
