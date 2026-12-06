package com.randomappsinc.studentpicker.grouping;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Unit tests for {@link GroupMakingSettings}.
 */
public class GroupMakingSettingsTest {

    @Test
    public void defaults() {
        GroupMakingSettings s = new GroupMakingSettings(20);
        assertEquals(2, s.getNumOfNamesPerGroup());
        assertEquals(0, s.getNumOfGroups());
    }

    @Test
    public void setNumOfNamesPerGroup_updatesValue() {
        GroupMakingSettings s = new GroupMakingSettings(20);
        s.setNumOfNamesPerGroup(3);
        assertEquals(3, s.getNumOfNamesPerGroup());
    }

    @Test
    public void setNumOfGroups_updatesValue() {
        GroupMakingSettings s = new GroupMakingSettings(20);
        s.setNumOfGroups(4);
        assertEquals(4, s.getNumOfGroups());
    }

    @Test
    public void getNameListSize_returnsConstructionValue() {
        GroupMakingSettings s = new GroupMakingSettings(42);
        assertEquals(42, s.getNameListSize());
    }

    @Test
    public void zeroSizeList_returnsZero() {
        GroupMakingSettings s = new GroupMakingSettings(0);
        assertEquals(0, s.getNameListSize());
    }
}
