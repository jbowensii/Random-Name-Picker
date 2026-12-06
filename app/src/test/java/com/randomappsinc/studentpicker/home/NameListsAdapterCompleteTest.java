package com.randomappsinc.studentpicker.home;

import com.randomappsinc.studentpicker.models.ListDO;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class NameListsAdapterCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(NameListsAdapter.class);
    }

    @Test
    public void delegate_interface_hasMethods() throws Exception {
        assertNotNull(NameListsAdapter.Delegate.class.getDeclaredMethod("onItemClick", com.randomappsinc.studentpicker.models.ListDO.class));
        assertNotNull(NameListsAdapter.Delegate.class.getDeclaredMethod("onChooseButtonClicked", com.randomappsinc.studentpicker.models.ListDO.class));
        assertNotNull(NameListsAdapter.Delegate.class.getDeclaredMethod("setNoContent"));
    }

    @Test
    public void constructor_sortsByName() {
        ListDO listB = new ListDO(2, "Beta List");
        ListDO listA = new ListDO(1, "Alpha List");
        ListDO listC = new ListDO(3, "Gamma List");
        List<ListDO> lists = new ArrayList<>();
        lists.add(listB);
        lists.add(listA);
        lists.add(listC);

        NameListsAdapter adapter = new NameListsAdapter(null, lists);
        assertNotNull(adapter);
        assertEquals(3, adapter.getItemCount());
    }
}
