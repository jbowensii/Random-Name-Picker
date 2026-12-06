package com.randomappsinc.studentpicker.grouping;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class GroupMakingSettingsTest2 {

    @Test
    public void constructor_setsDefaults() {
        GroupMakingSettings settings = new GroupMakingSettings(20);
        assertEquals(20, settings.getNameListSize()); // package-private, accessible in same package
        assertEquals(2, settings.getNumOfNamesPerGroup());
        assertEquals(0, settings.getNumOfGroups());
    }

    @Test
    public void setNumOfNamesPerGroup_roundTrip() {
        GroupMakingSettings settings = new GroupMakingSettings(10);
        settings.setNumOfNamesPerGroup(3);
        assertEquals(3, settings.getNumOfNamesPerGroup());
    }

    @Test
    public void setNumOfGroups_roundTrip() {
        GroupMakingSettings settings = new GroupMakingSettings(10);
        settings.setNumOfGroups(4);
        assertEquals(4, settings.getNumOfGroups());
    }

    @Test
    public void defaultNamesPerGroup_isTwo() {
        GroupMakingSettings settings = new GroupMakingSettings(5);
        assertEquals(2, settings.getNumOfNamesPerGroup());
    }
}
