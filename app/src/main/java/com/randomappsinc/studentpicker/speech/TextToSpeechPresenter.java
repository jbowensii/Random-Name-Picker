package com.randomappsinc.studentpicker.speech;

import java.util.Locale;

/**
 * Pure-Java presenter for text-to-speech language mapping.
 * Encapsulates locale selection from @Language int constants.
 */
public class TextToSpeechPresenter {

    public interface View {
        void speak(String text, Locale locale);
        void showTtsFailure();
    }

    private final View view;
    private final boolean enabled;
    private int currentLanguage;

    public TextToSpeechPresenter(View view, boolean enabled) {
        this.view = view;
        this.enabled = enabled;
        this.currentLanguage = 0; // ENGLISH default
    }

    public boolean isEnabled() {
        return enabled;
    }

    public int getCurrentLanguage() {
        return currentLanguage;
    }

    public void setLanguage(int languageCode) {
        this.currentLanguage = languageCode;
    }

    public Locale getLocaleForLanguage(int languageCode) {
        switch (languageCode) {
            case 0: return new Locale("en"); // ENGLISH
            case 1: return new Locale("es"); // SPANISH
            case 2: return new Locale("fr"); // FRENCH
            case 3: return new Locale("ja"); // JAPANESE
            case 4: return new Locale("pt"); // PORTUGUESE
            case 5: return new Locale("zh"); // CHINESE
            case 6: return new Locale("de"); // GERMAN
            case 7: return new Locale("it"); // ITALIAN
            case 8: return new Locale("ko"); // KOREAN
            case 9: return new Locale("hi"); // HINDI
            case 10: return new Locale("bn"); // BENGALI
            case 11: return new Locale("ru"); // RUSSIAN
            case 12: return new Locale("nb"); // NORWEGIAN
            default: return Locale.getDefault();
        }
    }

    public void speak(String text) {
        if (!enabled) {
            view.showTtsFailure();
            return;
        }
        Locale locale = getLocaleForLanguage(currentLanguage);
        view.speak(text, locale);
    }
}
