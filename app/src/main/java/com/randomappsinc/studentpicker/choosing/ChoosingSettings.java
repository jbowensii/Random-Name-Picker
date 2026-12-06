package com.randomappsinc.studentpicker.choosing;

import com.randomappsinc.studentpicker.common.Language;

/**
 * Holds a user's choosing preferences for a single name list.
 * <p>
 * ChoosingSettings is a plain data holder (POJO) that stores all the toggles and numbers that
 * control how random picking behaves on the choosing screen. It is persisted to the database
 * by DataSource and restored when the user returns to a list.
 * <p>
 * For a CS graduate:
 *   - presentationMode: when on, the app displays chosen names in a large, presentation-friendly
 *     format suitable for projecting to a class.
 *   - withReplacement: when on, chosen names go back in the pool and can be picked again in the
 *     same session. When off, each name is removed after being chosen.
 *   - automaticTts: when on, the app speaks each chosen name aloud automatically using
 *     text-to-speech.
 *   - showAsList: when on, chosen names are shown as a scrollable list rather than one at a
 *     time.
 *   - numNamesToChoose: how many names to pick in a single choosing action. Clamped to a
 *     minimum of 1 in setNumNamesToChoose() so the app never tries to choose zero names.
 *   - speechLanguage: the language the TTS engine should use. Typed with @Language, a custom
 *     annotation that maps to constants in the Language class (e.g. ENGLISH, SPANISH).
 *   - preventDuplicates: when on, only unique names are considered regardless of amount, so a
 *     student with a high amount can't dominate the results.
 *   - @Language: a custom annotation (defined in common.Language) used as a type qualifier to
 *     ensure only valid language constants are passed to speechLanguage setters/getters.
 */
public class ChoosingSettings {

    private boolean presentationMode;
    private boolean withReplacement;
    private boolean automaticTts;
    private boolean showAsList;
    private int numNamesToChoose;
    private @Language int speechLanguage;
    private boolean preventDuplicates;

    /**
     * Creates default choosing settings: presentation mode off, with-replacement off,
     * automatic TTS off, show as list off, one name to choose, default language, and
     * prevent-duplicates off.
     */
    public ChoosingSettings() {
        this.numNamesToChoose = 1;
    }

    public boolean isPresentationModeEnabled() {
        return presentationMode;
    }

    public void setPresentationMode(boolean presentationMode) {
        this.presentationMode = presentationMode;
    }

    public boolean getWithReplacement() {
        return withReplacement;
    }

    public void setWithReplacement(boolean withReplacement) {
        this.withReplacement = withReplacement;
    }

    public boolean getAutomaticTts() {
        return automaticTts;
    }

    public void setAutomaticTts(boolean automaticTts) {
        this.automaticTts = automaticTts;
    }

    public boolean getShowAsList() {
        return showAsList;
    }

    public void setShowAsList(boolean showAsList) {
        this.showAsList = showAsList;
    }

    public int getNumNamesToChoose() {
        return numNamesToChoose;
    }

    /**
     * Sets how many names to pick per choosing action. Clamped to at least 1 so the app never
     * attempts to choose zero names.
     *
     * @param numNamesToChoose the requested number of names to choose
     */
    public void setNumNamesToChoose(int numNamesToChoose) {
        this.numNamesToChoose = Math.max(1, numNamesToChoose);
    }

    @Language
    public int getSpeechLanguage() {
        return speechLanguage;
    }

    public void setSpeechLanguage(@Language int speechLanguage) {
        this.speechLanguage = speechLanguage;
    }

    public boolean getPreventDuplicates() {
        return preventDuplicates;
    }

    public void setPreventDuplicates(boolean preventDuplicates) {
        this.preventDuplicates = preventDuplicates;
    }
}
