package com.randomappsinc.studentpicker.speech;

import org.junit.Test;

import java.util.Locale;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class TextToSpeechPresenterTest {

    private static class FakeView implements TextToSpeechPresenter.View {
        String lastText = null;
        Locale lastLocale = null;
        boolean failureShown = false;

        @Override
        public void speak(String text, Locale locale) {
            this.lastText = text;
            this.lastLocale = locale;
        }

        @Override
        public void showTtsFailure() {
            failureShown = true;
        }
    }

    @Test
    public void disabled_speak_showsFailure() {
        FakeView view = new FakeView();
        TextToSpeechPresenter p = new TextToSpeechPresenter(view, false);
        p.speak("Hello");

        assertTrue(view.failureShown);
        assertEquals(null, view.lastText);
    }

    @Test
    public void enabled_speak_usesLocale() {
        FakeView view = new FakeView();
        TextToSpeechPresenter p = new TextToSpeechPresenter(view, true);
        p.speak("Hello");

        assertNotNull(view.lastText);
        assertNotNull(view.lastLocale);
        assertEquals("en", view.lastLocale.getLanguage());
    }

    @Test
    public void getLocaleForLanguage_spanish() {
        FakeView view = new FakeView();
        TextToSpeechPresenter p = new TextToSpeechPresenter(view, true);
        Locale locale = p.getLocaleForLanguage(1);
        assertEquals(new Locale("es"), locale);
    }

    @Test
    public void getLocaleForLanguage_unknown_returnsDefault() {
        FakeView view = new FakeView();
        TextToSpeechPresenter p = new TextToSpeechPresenter(view, true);
        Locale locale = p.getLocaleForLanguage(99);
        assertEquals(Locale.getDefault(), locale);
    }

    @Test
    public void setLanguage_changesCode() {
        FakeView view = new FakeView();
        TextToSpeechPresenter p = new TextToSpeechPresenter(view, true);
        p.setLanguage(4);
        assertEquals(4, p.getCurrentLanguage());
        assertEquals(new Locale("pt"), p.getLocaleForLanguage(4));
    }
}
