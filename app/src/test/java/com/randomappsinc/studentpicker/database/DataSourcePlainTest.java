package com.randomappsinc.studentpicker.database;

import com.randomappsinc.studentpicker.models.ListDO;
import com.randomappsinc.studentpicker.models.NameDO;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class DataSourcePlainTest {

    @Test
    public void classExists() {
        assertNotNull(DataSource.class);
    }

    @Test
    public void listDO_hasFields() {
        ListDO list = new ListDO(1, "Test List");
        assertEquals(1, list.getId());
        assertEquals("Test List", list.getName());
    }

    @Test
    public void nameDO_hasFields() {
        NameDO name = new NameDO(1, "Alice", 1, null);
        assertEquals(1, name.getId());
        assertEquals("Alice", name.getName());
        assertEquals(1, name.getAmount());
        assertEquals(null, name.getPhotoUri());
    }
}
