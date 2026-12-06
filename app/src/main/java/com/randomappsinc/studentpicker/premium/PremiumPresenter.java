package com.randomappsinc.studentpicker.premium;

/**
 * Pure-Java presenter for premium gating.
 * Handles feature-lock decisions and backdoor validation.
 */
public class PremiumPresenter {

    public interface View {
        void showLockedFeature(String featureName);
        void showUnlocked();
    }

    public interface LicenseStore {
        boolean isPremiumUnlocked();
    }

    private static final String LOCKED_FEATURE = "Premium Feature";

    private final View view;
    private final LicenseStore store;
    private final String backdoorPassword;

    public PremiumPresenter(View view, LicenseStore store, String backdoorPassword) {
        this.view = view;
        this.store = store;
        this.backdoorPassword = backdoorPassword;
    }

    public boolean isFeatureLocked() {
        return !store.isPremiumUnlocked();
    }

    public void onFeatureTapped() {
        if (isFeatureLocked()) {
            view.showLockedFeature(LOCKED_FEATURE);
        } else {
            view.showUnlocked();
        }
    }

    public boolean validateBackdoor(String input) {
        return backdoorPassword != null && backdoorPassword.equals(input);
    }
}
