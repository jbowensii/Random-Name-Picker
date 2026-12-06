package com.randomappsinc.studentpicker.choosing;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ChoosingSettingsPlainTest {

    @Test
    public void defaults() {
        ChoosingSettings settings = new ChoosingSettings();
        assertEquals(1, settings.getNumNamesToChoose());
        assertFalse(settings.isPresentationModeEnabled());
        assertFalse(settings.getWithReplacement());
        assertFalse(settings.getAutomaticTts());
        assertFalse(settings.getShowAsList());
        assertFalse(settings.getPreventDuplicates());
        assertEquals(0, settings.getSpeechLanguage());
    }

    @Test
    public void setNumNamesToChoose_clampsToMinimumOne() {
        ChoosingSettings settings = new ChoosingSettings();
        settings.setNumNamesToChoose(0);
        assertEquals(1, settings.getNumNamesToChoose());
        settings.setNumNamesToChoose(-5);
        assertEquals(1, settings.getNumNamesToChoose());
        settings.setNumNamesToChoose(10);
        assertEquals(10, settings.getNumNamesToChoose());
    }

    @Test
    public void presentationMode_roundTrip() {
        ChoosingSettings settings = new ChoosingSettings();
        settings.setPresentationMode(true);
        assertTrue(settings.isPresentationModeEnabled());
        settings.setPresentationMode(false);
        assertFalse(settings.isPresentationModeEnabled());
    }

    @Test
    public void withReplacement_roundTrip() {
        ChoosingSettings settings = new ChoosingSettings();
        settings.setWithReplacement(true);
        assertTrue(settings.getWithReplacement());
    }

    @Test
    public void automaticTts_roundTrip() {
        ChoosingSettings settings = new ChoosingSettings();
        settings.setAutomaticTts(true);
        assertTrue(settings.getAutomaticTts());
    }

    @Test
    public void showAsList_roundTrip() {
        ChoosingSettings settings = new ChoosingSettings();
        settings.setShowAsList(true);
        assertTrue(settings.getShowAsList());
    }

    @Test
    public void preventDuplicates_roundTrip() {
        ChoosingSettings settings = new ChoosingSettings();
        settings.setPreventDuplicates(true);
        assertTrue(settings.getPreventDuplicates());
    }

    @Test
    public void speechLanguage_roundTrip() {
        ChoosingSettings settings = new ChoosingSettings();
        settings.setSpeechLanguage(1);
        assertEquals(1, settings.getSpeechLanguage());
        settings.setSpeechLanguage(2);
        assertEquals(2, settings.getSpeechLanguage());
    }
}
