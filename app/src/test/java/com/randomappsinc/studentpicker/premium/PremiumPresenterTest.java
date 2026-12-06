package com.randomappsinc.studentpicker.premium;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PremiumPresenterTest {

    private static class FakeStore implements PremiumPresenter.LicenseStore {
        boolean premium = false;

        @Override
        public boolean isPremiumUnlocked() {
            return premium;
        }
    }

    private static class FakeView implements PremiumPresenter.View {
        String lastLockedFeature = null;
        boolean unlockedShown = false;

        @Override
        public void showLockedFeature(String featureName) {
            lastLockedFeature = featureName;
        }

        @Override
        public void showUnlocked() {
            unlockedShown = true;
        }
    }

    private PremiumPresenter presenter;
    private FakeStore store;
    private FakeView view;

    @Before
    public void setUp() {
        store = new FakeStore();
        view = new FakeView();
        presenter = new PremiumPresenter(view, store, "premium");
    }

    @Test
    public void isFeatureLocked_whenNotPremium_returnsTrue() {
        assertTrue(presenter.isFeatureLocked());
    }

    @Test
    public void isFeatureLocked_whenPremium_returnsFalse() {
        store.premium = true;
        assertFalse(presenter.isFeatureLocked());
    }

    @Test
    public void onFeatureTapped_whenLocked_showsLocked() {
        presenter.onFeatureTapped();
        assertFalse(view.unlockedShown);
    }

    @Test
    public void onFeatureTapped_whenUnlocked_showsUnlocked() {
        store.premium = true;
        presenter.onFeatureTapped();
        assertTrue(view.unlockedShown);
    }

    @Test
    public void validateBackdoor_correctPassword_returnsTrue() {
        assertTrue(presenter.validateBackdoor("premium"));
    }

    @Test
    public void validateBackdoor_wrongPassword_returnsFalse() {
        assertFalse(presenter.validateBackdoor("wrong"));
    }

    @Test
    public void validateBackdoor_null_returnsFalse() {
        assertFalse(presenter.validateBackdoor(null));
    }
}
