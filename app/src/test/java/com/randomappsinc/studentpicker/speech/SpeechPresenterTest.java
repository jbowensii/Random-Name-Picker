package com.randomappsinc.studentpicker.speech;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

public class SpeechPresenterTest {

    private static class FakeView implements SpeechPresenter.View {
        String lastLanguage = null;
        boolean ttsErrorShown = false;
        boolean listeningStarted = false;

        @Override
        public void showLanguageUpdated(String languageCode) {
            this.lastLanguage = languageCode;
        }

        @Override
        public void showTtsError() {
            this.ttsErrorShown = true;
        }

        @Override
        public void startListening() {
            this.listeningStarted = true;
        }
    }

    private FakeView view;
    private SpeechPresenter presenter;

    @Before
    public void setUp() {
        view = new FakeView();
        presenter = new SpeechPresenter(view, "en");
    }

    @Test
    public void initialLanguage_isSet() {
        assertEquals("en", presenter.getCurrentLanguage());
    }

    @Test
    public void setLanguage_validCode_updatesAndNotifies() {
        presenter.setLanguage("es");
        assertEquals("es", presenter.getCurrentLanguage());
        assertEquals("es", view.lastLanguage);
    }

    @Test
    public void setLanguage_nullOrEmpty_ignored() {
        presenter.setLanguage(null);
        assertEquals("en", presenter.getCurrentLanguage());

        presenter.setLanguage("   ");
        assertEquals("en", presenter.getCurrentLanguage());
    }

    @Test
    public void onSpeechInputRequested_withPermission_startsListening() {
        presenter.onSpeechInputRequested(true);
        assertTrue(view.listeningStarted);
    }

    @Test
    public void onSpeechInputRequested_withoutPermission_doesNotStart() {
        presenter.onSpeechInputRequested(false);
        assertFalse(view.listeningStarted);
    }

    @Test
    public void onTtsFailure_showsError() {
        presenter.onTtsFailure();
        assertTrue(view.ttsErrorShown);
    }
}
