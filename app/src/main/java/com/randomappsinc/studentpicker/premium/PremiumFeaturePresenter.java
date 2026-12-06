package com.randomappsinc.studentpicker.premium;

/**
 * Pure-Java presenter for premium feature gating logic.
 * Encapsulates unlock decisions and feature routing.
 */
public class PremiumFeaturePresenter {

    public interface View {
        void openFeature();
        void showPremiumMessage(String featureName);
        void openBuyPremium();
    }

    public interface LicenseStore {
        boolean isOnFreeVersion();
    }

    private final View view;
    private final LicenseStore store;
    private final String featureName;

    public PremiumFeaturePresenter(View view, LicenseStore store, String featureName) {
        this.view = view;
        this.store = store;
        this.featureName = featureName;
    }

    public void onFeatureRequested() {
        if (store.isOnFreeVersion()) {
            view.showPremiumMessage(featureName);
            view.openBuyPremium();
        } else {
            view.openFeature();
        }
    }

    public boolean isFeatureAvailable() {
        return !store.isOnFreeVersion();
    }
}
