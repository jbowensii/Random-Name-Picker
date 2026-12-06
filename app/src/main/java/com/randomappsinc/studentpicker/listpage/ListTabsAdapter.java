package com.randomappsinc.studentpicker.listpage;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ListTabsAdapter extends FragmentStateAdapter {

    private final String[] tabTitles;
    private final int listId;

    ListTabsAdapter(FragmentActivity fragmentActivity, int listId, String[] tabTitles) {
        super(fragmentActivity);
        this.tabTitles = tabTitles;
        this.listId = listId;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return ChoosingOptionsFragment.getInstance(listId);
            case 1:
                return EditListOptionsFragment.getInstance(listId);
            case 2:
                return PremiumOptionsFragment.getInstance(listId);
            default:
                throw new IllegalArgumentException("There should only be 3 tabs!");
        }
    }

    @Override
    public int getItemCount() {
        return tabTitles.length;
    }

    /**
     * Returns the tab title for the given position. Used by the {@link
     * com.google.android.material.tabs.TabLayoutMediator} wiring in the activity.
     */
    String getTabTitle(int position) {
        return tabTitles[position];
    }
}
