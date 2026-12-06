package com.randomappsinc.studentpicker.speech;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class SpeechToTextPresenterTest {

    private static class FakeView implements SpeechToTextPresenter.View {
        String partial = null;
        String finalResult = null;
        boolean retryShown = false;
        boolean listeningShown = false;

        @Override
        public void showPartialResult(String text) { this.partial = text; }

        @Override
        public void showFinalResult(String text) { this.finalResult = text; }

        @Override
        public void showRetryState() { retryShown = true; }

        @Override
        public void showListeningState() { listeningShown = true; }
    }

    @Test
    public void onPartialResults_picksLastTranscription() {
        FakeView view = new FakeView();
        SpeechToTextPresenter p = new SpeechToTextPresenter(view);

        List<String> partials = new ArrayList<>();
        partials.add("alic");
        partials.add("alice");
        p.onPartialResults(partials);

        assertEquals("alice", view.partial);
    }

    @Test
    public void onPartialResults_empty_noPartialShown() {
        FakeView view = new FakeView();
        SpeechToTextPresenter p = new SpeechToTextPresenter(view);
        p.onPartialResults(new ArrayList<>());

        assertNull(view.partial);
    }

    @Test
    public void onFinalResults_withMatch_showsResult() {
        FakeView view = new FakeView();
        SpeechToTextPresenter p = new SpeechToTextPresenter(view);
        List<String> matches = new ArrayList<>();
        matches.add("Alice");

        p.onFinalResults(matches);

        assertEquals("Alice", view.finalResult);
    }

    @Test
    public void onFinalResults_empty_showsRetry() {
        FakeView view = new FakeView();
        SpeechToTextPresenter p = new SpeechToTextPresenter(view);
        p.onFinalResults(new ArrayList<>());

        assertTrue(view.retryShown);
    }

    @Test
    public void onError_showsRetry() {
        FakeView view = new FakeView();
        SpeechToTextPresenter p = new SpeechToTextPresenter(view);
        p.onError();
        assertTrue(view.retryShown);
    }

    @Test
    public void onReady_showsListening() {
        FakeView view = new FakeView();
        SpeechToTextPresenter p = new SpeechToTextPresenter(view);
        p.onReady();
        assertTrue(view.listeningShown);
    }
}
