package com.randomappsinc.studentpicker.listpage;

import java.util.ArrayList;
import java.util.List;

/**
 * Pure-Java presenter for list options tab switching.
 * Encapsulates tab selection state and navigation decisions.
 */
public class ListOptionsPresenter {

    public interface View {
        void showOption(int position, String text, String icon);
        void onTabSelected(int position);
    }

    private final View view;
    private final List<String> options = new ArrayList<>();
    private final List<String> icons = new ArrayList<>();
    private int selectedPosition = 0;

    public ListOptionsPresenter(View view, List<String> options, List<String> icons) {
        this.view = view;
        if (options != null) this.options.addAll(options);
        if (icons != null) this.icons.addAll(icons);
    }

    public int getItemCount() {
        return options.size();
    }

    public int getSelectedPosition() {
        return selectedPosition;
    }

    public void onTabSelected(int position) {
        if (position < 0 || position >= options.size()) {
            return;
        }
        selectedPosition = position;
        view.onTabSelected(position);
    }

    public String getOptionText(int position) {
        if (position >= 0 && position < options.size()) {
            return options.get(position);
        }
        return null;
    }

    public String getOptionIcon(int position) {
        if (position >= 0 && position < icons.size()) {
            return icons.get(position);
        }
        return null;
    }
}
