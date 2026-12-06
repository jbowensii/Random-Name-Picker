package com.randomappsinc.studentpicker.settings;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

public class SettingsPresenterTest {

    private static class FakeStore implements SettingsPresenter.PreferencesStore {
        int theme = 0;
        boolean shake = false;

        @Override
        public int getThemeMode() { return theme; }
        @Override
        public void setThemeMode(int themeMode) { this.theme = themeMode; }
        @Override
        public boolean isShakeEnabled() { return shake; }
        @Override
        public void setShakeEnabled(boolean enabled) { this.shake = enabled; }
    }

    private static class FakeView implements SettingsPresenter.View {
        int lastTheme = -1;
        Boolean lastShake = null;
        boolean backupOpened = false;
        boolean licensesOpened = false;

        @Override
        public void showThemeChanged(int themeMode) { this.lastTheme = themeMode; }
        @Override
        public void showShakeToggled(boolean enabled) { this.lastShake = enabled; }
        @Override
        public void openBackupRestore() { this.backupOpened = true; }
        @Override
        public void openLicenses() { this.licensesOpened = true; }
    }

    private FakeStore store;
    private FakeView view;
    private SettingsPresenter presenter;

    @Before
    public void setUp() {
        store = new FakeStore();
        view = new FakeView();
        presenter = new SettingsPresenter(view, store);
    }

    @Test
    public void onThemeSelected_persistsAndNotifies() {
        presenter.onThemeSelected(2);
        assertEquals(2, store.getThemeMode());
        assertEquals(2, view.lastTheme);
    }

    @Test
    public void onShakeToggled_persistsAndNotifies() {
        presenter.onShakeToggled(true);
        assertTrue(store.isShakeEnabled());
        assertEquals(Boolean.TRUE, view.lastShake);

        presenter.onShakeToggled(false);
        assertFalse(store.isShakeEnabled());
        assertEquals(Boolean.FALSE, view.lastShake);
    }

    @Test
    public void onBackupRestoreClicked_navigates() {
        presenter.onBackupRestoreClicked();
        assertTrue(view.backupOpened);
    }

    @Test
    public void onLicensesClicked_navigates() {
        presenter.onLicensesClicked();
        assertTrue(view.licensesOpened);
    }
}
