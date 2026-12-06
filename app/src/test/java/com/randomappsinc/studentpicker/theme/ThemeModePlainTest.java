package com.randomappsinc.studentpicker.theme;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ThemeModePlainTest {

    @Test
    public void lightConstant() { assertEquals(0, ThemeMode.LIGHT); }

    @Test
    public void darkConstant() { assertEquals(1, ThemeMode.DARK); }

    @Test
    public void followSystemConstant() { assertEquals(2, ThemeMode.FOLLOW_SYSTEM); }
}
