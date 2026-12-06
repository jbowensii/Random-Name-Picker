package com.randomappsinc.studentpicker.models;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class NameDOPlainTest {

    @Test
    public void defaultConstructor() {
        NameDO name = new NameDO();
        assertEquals(0, name.getId());
        assertNull(name.getName());
        assertEquals(0, name.getAmount());
        assertNull(name.getPhotoUri());
    }

    @Test
    public void allArgsConstructor() {
        NameDO name = new NameDO(1, "Alice", 3, "uri://photo");
        assertEquals(1, name.getId());
        assertEquals("Alice", name.getName());
        assertEquals(3, name.getAmount());
        assertEquals("uri://photo", name.getPhotoUri());
    }

    @Test
    public void setters() {
        NameDO name = new NameDO();
        name.setId(5);
        name.setName("Bob");
        name.setAmount(2);
        name.setPhotoUri("uri://photo2");
        assertEquals(5, name.getId());
        assertEquals("Bob", name.getName());
        assertEquals(2, name.getAmount());
        assertEquals("uri://photo2", name.getPhotoUri());
    }
}
