package com.randomappsinc.studentpicker.speech;

import java.util.Locale;

/**
 * Pure-Java presenter for speech settings and TTS coordination.
 */
public class SpeechPresenter {

    public interface View {
        void showLanguageUpdated(String languageCode);
        void showTtsError();
        void startListening();
    }

    private final View view;
    private String currentLanguage;

    public SpeechPresenter(View view, String defaultLanguage) {
        this.view = view;
        this.currentLanguage = defaultLanguage != null ? defaultLanguage : Locale.getDefault().getLanguage();
    }

    public String getCurrentLanguage() {
        return currentLanguage;
    }

    public void setLanguage(String languageCode) {
        if (languageCode != null && !languageCode.trim().isEmpty()) {
            this.currentLanguage = languageCode.trim();
            view.showLanguageUpdated(this.currentLanguage);
        }
    }

    public void onSpeechInputRequested(boolean hasRecordAudioPermission) {
        if (hasRecordAudioPermission) {
            view.startListening();
        }
    }

    public void onTtsFailure() {
        view.showTtsError();
    }
}
