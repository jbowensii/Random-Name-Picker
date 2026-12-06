package com.randomappsinc.studentpicker.choosing;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Unit tests for {@link ChoosingSettings}.
 *
 * <p>Pure JVM test: ChoosingSettings holds no Android framework references.
 */
public class ChoosingSettingsTest {

    @Test
    public void defaults() {
        ChoosingSettings s = new ChoosingSettings();
        assertEquals(1, s.getNumNamesToChoose());
        assertFalse(s.isPresentationModeEnabled());
        assertFalse(s.getWithReplacement());
        assertFalse(s.getAutomaticTts());
        assertFalse(s.getShowAsList());
        assertFalse(s.getPreventDuplicates());
    }

    @Test
    public void setNumNamesToChoose_clampsToMinimumOne() {
        ChoosingSettings s = new ChoosingSettings();
        s.setNumNamesToChoose(0);
        assertEquals(1, s.getNumNamesToChoose());

        s.setNumNamesToChoose(-5);
        assertEquals(1, s.getNumNamesToChoose());

        s.setNumNamesToChoose(7);
        assertEquals(7, s.getNumNamesToChoose());
    }

    @Test
    public void booleanFlags_toggleIndependently() {
        ChoosingSettings s = new ChoosingSettings();
        s.setPresentationMode(true);
        s.setWithReplacement(true);
        s.setAutomaticTts(true);
        s.setShowAsList(true);
        s.setPreventDuplicates(true);

        assertTrue(s.isPresentationModeEnabled());
        assertTrue(s.getWithReplacement());
        assertTrue(s.getAutomaticTts());
        assertTrue(s.getShowAsList());
        assertTrue(s.getPreventDuplicates());

        s.setPresentationMode(false);
        s.setWithReplacement(false);
        s.setAutomaticTts(false);
        s.setShowAsList(false);
        s.setPreventDuplicates(false);

        assertFalse(s.isPresentationModeEnabled());
        assertFalse(s.getWithReplacement());
        assertFalse(s.getAutomaticTts());
        assertFalse(s.getShowAsList());
        assertFalse(s.getPreventDuplicates());
    }
}
