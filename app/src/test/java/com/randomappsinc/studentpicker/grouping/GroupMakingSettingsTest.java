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
}
