package com.randomappsinc.studentpicker.grouping;

import com.randomappsinc.studentpicker.models.ListInfo;
import com.randomappsinc.studentpicker.models.NameDO;

import java.util.List;

/**
 * Pure-Java presenter for GroupMakingActivity.
 * Handles group creation validation, list partitioning decisions,
 * and empty-state view logic.
 */
public class GroupMakingPresenter {

    public interface View {
        void showGroups(List<List<NameDO>> groups);
        void showEmptyState(boolean show);
    }

    public interface GroupMaker {
        List<List<NameDO>> createGroups(ListInfo listInfo,
                                        int namesPerGroup, int numGroups);
    }

    private final View view;
    private final GroupMaker groupMaker;
    private final ListInfo listInfo;
    private int numNamesPerGroup;
    private int numGroups;

    public GroupMakingPresenter(View view, GroupMaker groupMaker,
                                ListInfo listInfo,
                                int numNamesPerGroup, int numGroups) {
        this.view = view;
        this.groupMaker = groupMaker;
        this.listInfo = listInfo;
        this.numNamesPerGroup = numNamesPerGroup;
        this.numGroups = numGroups;
    }

    public void updateSettings(int numNamesPerGroup, int numGroups) {
        this.numNamesPerGroup = numNamesPerGroup;
        this.numGroups = numGroups;
    }

    public boolean canMakeGroups() {
        return listInfo.getNumNames() > 0;
    }

    public void makeGroups() {
        if (!canMakeGroups()) {
            view.showEmptyState(true);
            return;
        }
        view.showEmptyState(false);
        List<List<NameDO>> groups =
                groupMaker.createGroups(listInfo, numNamesPerGroup, numGroups);
        view.showGroups(groups);
    }

    public ListInfo getListInfo() { return listInfo; }
    public int getNumNamesPerGroup() { return numNamesPerGroup; }
    public int getNumGroups() { return numGroups; }
}
