package com.randomappsinc.studentpicker.settings;

/**
 * Pure-Java presenter for user settings and preferences.
 */
public class SettingsPresenter {

    public interface View {
        void showThemeChanged(int themeMode);
        void showShakeToggled(boolean enabled);
        void openBackupRestore();
        void openLicenses();
    }

    public interface PreferencesStore {
        int getThemeMode();
        void setThemeMode(int themeMode);
        boolean isShakeEnabled();
        void setShakeEnabled(boolean enabled);
    }

    private final View view;
    private final PreferencesStore store;

    public SettingsPresenter(View view, PreferencesStore store) {
        this.view = view;
        this.store = store;
    }

    public void onThemeSelected(int themeMode) {
        store.setThemeMode(themeMode);
        view.showThemeChanged(themeMode);
    }

    public void onShakeToggled(boolean enabled) {
        store.setShakeEnabled(enabled);
        view.showShakeToggled(enabled);
    }

    public void onBackupRestoreClicked() {
        view.openBackupRestore();
    }

    public void onLicensesClicked() {
        view.openLicenses();
    }
}
