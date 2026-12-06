package com.randomappsinc.studentpicker.listpage;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class ListOptionsPresenterTest {

    private static class FakeView implements ListOptionsPresenter.View {
        int lastSelected = -1;

        @Override
        public void showOption(int position, String text, String icon) {}

        @Override
        public void onTabSelected(int position) {
            lastSelected = position;
        }
    }

    @Test
    public void getItemCount_returnsOptionsSize() {
        List<String> options = Arrays.asList("Edit", "Delete", "Export");
        List<String> icons = Arrays.asList("pencil", "trash", "share");
        FakeView view = new FakeView();
        ListOptionsPresenter p = new ListOptionsPresenter(view, options, icons);
        assertEquals(3, p.getItemCount());
    }

    @Test
    public void onTabSelected_updatesSelection() {
        List<String> options = Arrays.asList("Edit", "Delete", "Export");
        FakeView view = new FakeView();
        ListOptionsPresenter p = new ListOptionsPresenter(view, options, null);
        p.onTabSelected(1);
        assertEquals(1, p.getSelectedPosition());
        assertEquals(1, view.lastSelected);
    }

    @Test
    public void onTabSelected_outOfBounds_ignored() {
        List<String> options = Arrays.asList("Edit");
        FakeView view = new FakeView();
        ListOptionsPresenter p = new ListOptionsPresenter(view, options, null);
        p.onTabSelected(5);
        assertEquals(0, p.getSelectedPosition());
    }

    @Test
    public void getOptionText_returnsCorrectValue() {
        List<String> options = Arrays.asList("Edit", "Delete");
        FakeView view = new FakeView();
        ListOptionsPresenter p = new ListOptionsPresenter(view, options, null);
        assertEquals("Edit", p.getOptionText(0));
        assertEquals("Delete", p.getOptionText(1));
        assertNull(p.getOptionText(99));
    }
}
