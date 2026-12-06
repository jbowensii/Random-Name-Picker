package com.randomappsinc.studentpicker.choosing;

import com.randomappsinc.studentpicker.common.Language;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ChoosingSettingsCompleteTest {

    @Test
    public void defaults() {
        ChoosingSettings settings = new ChoosingSettings();
        assertEquals(1, settings.getNumNamesToChoose());
        assertEquals(false, settings.isPresentationModeEnabled());
        assertEquals(false, settings.getWithReplacement());
        assertEquals(false, settings.getAutomaticTts());
        assertEquals(false, settings.getShowAsList());
        assertEquals(false, settings.getPreventDuplicates());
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
        assertEquals(true, settings.isPresentationModeEnabled());
        settings.setPresentationMode(false);
        assertEquals(false, settings.isPresentationModeEnabled());
    }

    @Test
    public void withReplacement_roundTrip() {
        ChoosingSettings settings = new ChoosingSettings();
        settings.setWithReplacement(true);
        assertEquals(true, settings.getWithReplacement());
    }

    @Test
    public void automaticTts_roundTrip() {
        ChoosingSettings settings = new ChoosingSettings();
        settings.setAutomaticTts(true);
        assertEquals(true, settings.getAutomaticTts());
    }

    @Test
    public void showAsList_roundTrip() {
        ChoosingSettings settings = new ChoosingSettings();
        settings.setShowAsList(true);
        assertEquals(true, settings.getShowAsList());
    }

    @Test
    public void preventDuplicates_roundTrip() {
        ChoosingSettings settings = new ChoosingSettings();
        settings.setPreventDuplicates(true);
        assertEquals(true, settings.getPreventDuplicates());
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
