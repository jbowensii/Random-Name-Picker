package com.randomappsinc.studentpicker.models;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * Unit tests for {@link NameDO}.
 */
public class NameDOTest {

    @Test
    public void defaultConstructor_createsEmptyNameDO() {
        NameDO nameDO = new NameDO();
        assertNotNull(nameDO);
        assertEquals(0, nameDO.getId());
        assertEquals(0, nameDO.getAmount());
        assertNull(nameDO.getName());
        assertNull(nameDO.getPhotoUri());
    }

    @Test
    public void allArgsConstructor_setsAllFields() {
        NameDO nameDO = new NameDO(42, "Alice", 3, "content://photos/123");
        assertEquals(42, nameDO.getId());
        assertEquals("Alice", nameDO.getName());
        assertEquals(3, nameDO.getAmount());
        assertEquals("content://photos/123", nameDO.getPhotoUri());
    }

    @Test
    public void settersAndGetters_work() {
        NameDO nameDO = new NameDO();
        nameDO.setId(7);
        nameDO.setName("Bob");
        nameDO.setAmount(5);
        nameDO.setPhotoUri(null);
        assertEquals(7, nameDO.getId());
        assertEquals("Bob", nameDO.getName());
        assertEquals(5, nameDO.getAmount());
        assertNull(nameDO.getPhotoUri());
    }
}
