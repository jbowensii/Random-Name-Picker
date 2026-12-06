package com.randomappsinc.studentpicker.home;

import com.randomappsinc.studentpicker.models.ListDO;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * Pure-Java presenter for home screen list management.
 * Encapsulates list sorting, filtering, and empty-state decisions.
 */
public class NameListsPresenter {

    public static final Comparator<ListDO> LIST_SORTER =
            (listOne, listTwo) -> listOne.getName().toLowerCase(Locale.ROOT)
                    .compareTo(listTwo.getName().toLowerCase(Locale.ROOT));

    public interface View {
        void showLists(List<ListDO> lists);
        void showEmptyState(boolean empty);
    }

    private final View view;
    private final List<ListDO> allLists = new ArrayList<>();

    public NameListsPresenter(View view) {
        this.view = view;
    }

    public void loadLists(List<ListDO> lists) {
        allLists.clear();
        allLists.addAll(lists);
        refresh();
    }

    public void refresh() {
        List<ListDO> sorted = new ArrayList<>(allLists);
        sorted.sort(LIST_SORTER);
        view.showLists(sorted);
        view.showEmptyState(sorted.isEmpty());
    }

    public List<ListDO> getAllLists() {
        return new ArrayList<>(allLists);
    }
}
