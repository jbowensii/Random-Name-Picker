package com.randomappsinc.studentpicker.common;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class LanguageCompleteTest {

    @Test
    public void defaultConstant() { assertEquals(-1, Language.DEFAULT); }
    @Test
    public void englishConstant() { assertEquals(0, Language.ENGLISH); }
    @Test
    public void spanishConstant() { assertEquals(1, Language.SPANISH); }
    @Test
    public void frenchConstant() { assertEquals(2, Language.FRENCH); }
    @Test
    public void japaneseConstant() { assertEquals(3, Language.JAPANESE); }
    @Test
    public void portugueseConstant() { assertEquals(4, Language.PORTUGUESE); }
    @Test
    public void chineseConstant() { assertEquals(5, Language.CHINESE); }
    @Test
    public void germanConstant() { assertEquals(6, Language.GERMAN); }
    @Test
    public void italianConstant() { assertEquals(7, Language.ITALIAN); }
    @Test
    public void koreanConstant() { assertEquals(8, Language.KOREAN); }
    @Test
    public void hindiConstant() { assertEquals(9, Language.HINDI); }
    @Test
    public void bengaliConstant() { assertEquals(10, Language.BENGALI); }
    @Test
    public void russianConstant() { assertEquals(11, Language.RUSSIAN); }
    @Test
    public void norwegianConstant() { assertEquals(12, Language.NORWEGIAN); }
}
