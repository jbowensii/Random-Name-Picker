package com.randomappsinc.studentpicker.premium;

/**
 * Pure-Java presenter for payment flow decisions.
 * Encapsulates purchase result handling and listener routing.
 */
public class PaymentPresenter {

    public interface View {
        void onPurchaseSuccessful();
        void onAlreadyOwned();
        void onPaymentFailed();
        void onStartupFailed();
    }

    public interface LicenseStore {
        void markPremiumAcquired();
    }

    private final View view;
    private final LicenseStore store;

    public PaymentPresenter(View view, LicenseStore store) {
        this.view = view;
        this.store = store;
    }

    public void handlePurchaseResult(int responseCode, boolean hasPurchases, boolean userCanceled) {
        if (responseCode == 0 /* BillingResponseCode.OK */ && hasPurchases) {
            store.markPremiumAcquired();
            view.onPurchaseSuccessful();
        } else if (responseCode == 7 /* ITEM_ALREADY_OWNED */) {
            store.markPremiumAcquired();
            view.onAlreadyOwned();
        } else if (responseCode != 6 /* USER_CANCELED */ || userCanceled == false) {
            view.onPaymentFailed();
        }
    }

    public void handleBillingSetupResult(int responseCode) {
        if (responseCode == 7 /* ITEM_ALREADY_OWNED */) {
            store.markPremiumAcquired();
            view.onAlreadyOwned();
        } else if (responseCode != 0 /* OK */) {
            view.onStartupFailed();
        }
    }

    public void handleServiceDisconnected() {
        view.onPaymentFailed();
    }
}
