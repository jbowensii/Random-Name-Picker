package com.randomappsinc.studentpicker.common;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class LanguagePlainTest {

    @Test
    public void defaultConstant() { assertEquals(-1, Language.DEFAULT); }

    @Test
    public void englishConstant() { assertEquals(0, Language.ENGLISH); }

    @Test
    public void spanishConstant() { assertEquals(1, Language.SPANISH); }

    @Test
    public void frenchConstant() { assertEquals(2, Language.FRENCH); }

    @Test
    public void norwegianConstant() { assertEquals(12, Language.NORWEGIAN); }
}
