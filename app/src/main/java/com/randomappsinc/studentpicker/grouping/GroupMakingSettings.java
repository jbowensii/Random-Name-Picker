package com.randomappsinc.studentpicker.grouping;

/**
 * Holds the settings for the group-making feature, which divides a name list into groups.
 * <p>
 * GroupMakingSettings stores how many names should go in each group and how many groups to
 * create. It is used by the group-making screen and persisted to the database by DataSource.
 * <p>
 * For a CS graduate:
 *   - nameListSize: the total number of name instances in the list. Passed in at construction
 *     time so the feature knows how many students it is dividing up.
 *   - numOfNamesPerGroup: how many names belong in each group (default 2). For example, with
 *     20 students and 2 names per group, you get 10 groups.
 *   - numOfGroups: how many groups to create. This can be derived from nameListSize and
 *     numOfNamesPerGroup, but is stored separately so the user can override it.
 *   - Package-private getNameListSize(): intentionally not public — only classes in the
 *     grouping package need it, following the principle of least privilege.
 */
public class GroupMakingSettings {

    private static final int DEFAULT_NAMES_PER_GROUP = 2;

    private int nameListSize;
    private int numOfNamesPerGroup;
    private int numOfGroups;

    /**
     * Creates group-making settings for a list of the given size.
     *
     * @param nameListSize total number of name instances in the list being divided
     */
    public GroupMakingSettings(int nameListSize) {
        this.nameListSize = nameListSize;
        this.numOfNamesPerGroup = DEFAULT_NAMES_PER_GROUP;
    }

    public int getNumOfNamesPerGroup() {
        return numOfNamesPerGroup;
    }

    public void setNumOfNamesPerGroup(int numNamesPerGroup) {
        this.numOfNamesPerGroup = numNamesPerGroup;
    }

    public int getNumOfGroups() {
        return numOfGroups;
    }

    public void setNumOfGroups(int numOfGroups) {
        this.numOfGroups = numOfGroups;
    }

    int getNameListSize() {
        return nameListSize;
    }
}
