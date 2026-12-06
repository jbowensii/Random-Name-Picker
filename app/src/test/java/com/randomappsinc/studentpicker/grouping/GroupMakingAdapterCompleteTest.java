package com.randomappsinc.studentpicker.grouping;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class GroupMakingAdapterCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(GroupMakingAdapter.class);
    }

    @Test
    public void emptyAdapter_hasZeroItems() {
        GroupMakingAdapter adapter = new GroupMakingAdapter();
        assertEquals(0, adapter.getItemCount());
    }
}
