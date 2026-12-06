package com.randomappsinc.studentpicker.speech;

import java.util.List;

/**
 * Pure-Java presenter for speech-to-text UI state and result handling.
 * Encapsulates partial/final result processing and retry decisions.
 */
public class SpeechToTextPresenter {

    public interface View {
        void showPartialResult(String text);
        void showFinalResult(String text);
        void showRetryState();
        void showListeningState();
    }

    private final View view;

    public SpeechToTextPresenter(View view) {
        this.view = view;
    }

    public void onPartialResults(List<String> partialTranscriptions) {
        if (partialTranscriptions != null && !partialTranscriptions.isEmpty()) {
            String latest = partialTranscriptions.get(partialTranscriptions.size() - 1);
            view.showPartialResult(latest);
        }
    }

    public void onFinalResults(List<String> matches) {
        if (matches != null && !matches.isEmpty()) {
            view.showFinalResult(matches.get(0));
        } else {
            view.showRetryState();
        }
    }

    public void onError() {
        view.showRetryState();
    }

    public void onReady() {
        view.showListeningState();
    }
}
