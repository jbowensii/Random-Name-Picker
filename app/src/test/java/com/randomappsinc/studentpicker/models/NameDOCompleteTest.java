package com.randomappsinc.studentpicker.models;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class NameDOCompleteTest {

    @Test
    public void defaultConstructor() {
        NameDO nd = new NameDO();
        assertNotNull(nd);
        assertEquals(0, nd.getId());
        assertNull(nd.getName());
        assertEquals(0, nd.getAmount());
        assertNull(nd.getPhotoUri());
    }

    @Test
    public void fullConstructor() {
        NameDO nd = new NameDO(1, "Alice", 3, "content://photo/1");
        assertEquals(1, nd.getId());
        assertEquals("Alice", nd.getName());
        assertEquals(3, nd.getAmount());
        assertEquals("content://photo/1", nd.getPhotoUri());
    }

    @Test
    public void settersAndGetters() {
        NameDO nd = new NameDO();
        nd.setId(42);
        nd.setName("Bob");
        nd.setAmount(5);
        nd.setPhotoUri("content://photo/42");
        assertEquals(42, nd.getId());
        assertEquals("Bob", nd.getName());
        assertEquals(5, nd.getAmount());
        assertEquals("content://photo/42", nd.getPhotoUri());
    }
}
