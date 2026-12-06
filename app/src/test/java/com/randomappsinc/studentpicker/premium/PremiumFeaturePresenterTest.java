package com.randomappsinc.studentpicker.premium;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PremiumFeaturePresenterTest {

    private static class FakeStore implements PremiumFeaturePresenter.LicenseStore {
        boolean freeVersion = true;

        @Override
        public boolean isOnFreeVersion() {
            return freeVersion;
        }
    }

    private static class FakeView implements PremiumFeaturePresenter.View {
        boolean featureOpened = false;
        String premiumMessage = null;
        boolean buyPremiumOpened = false;

        @Override
        public void openFeature() { featureOpened = true; }

        @Override
        public void showPremiumMessage(String featureName) {
            premiumMessage = featureName;
        }

        @Override
        public void openBuyPremium() { buyPremiumOpened = true; }
    }

    @Test
    public void freeUser_featureRequested_showsPremiumAndOpensBuy() {
        FakeStore store = new FakeStore();
        FakeView view = new FakeView();
        PremiumFeaturePresenter p = new PremiumFeaturePresenter(view, store, "Photo Import");

        p.onFeatureRequested();

        assertTrue(view.buyPremiumOpened);
        assertEquals("Photo Import", view.premiumMessage);
        assertFalse(view.featureOpened);
        assertFalse(p.isFeatureAvailable());
    }

    @Test
    public void premiumUser_featureRequested_opensFeature() {
        FakeStore store = new FakeStore();
        store.freeVersion = false;
        FakeView view = new FakeView();
        PremiumFeaturePresenter p = new PremiumFeaturePresenter(view, store, "Photos");

        p.onFeatureRequested();

        assertTrue(view.featureOpened);
        assertFalse(view.buyPremiumOpened);
        assertTrue(p.isFeatureAvailable());
    }
}
