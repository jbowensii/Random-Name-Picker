package com.randomappsinc.studentpicker.premium;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

public class PaymentPresenterTest {

    private static class FakeStore implements PaymentPresenter.LicenseStore {
        boolean premiumMarked = false;

        @Override
        public void markPremiumAcquired() {
            premiumMarked = true;
        }
    }

    private static class FakeView implements PaymentPresenter.View {
        boolean successful = false;
        boolean alreadyOwned = false;
        boolean failed = false;
        boolean startupFailed = false;

        @Override
        public void onPurchaseSuccessful() { successful = true; }
        @Override
        public void onAlreadyOwned() { alreadyOwned = true; }
        @Override
        public void onPaymentFailed() { failed = true; }
        @Override
        public void onStartupFailed() { startupFailed = true; }
    }

    @Test
    public void handlePurchaseResult_ok_withPurchases_marksPremium() {
        FakeStore store = new FakeStore();
        FakeView view = new FakeView();
        PaymentPresenter p = new PaymentPresenter(view, store);

        p.handlePurchaseResult(0, true, false);

        assertTrue(store.premiumMarked);
        assertTrue(view.successful);
    }

    @Test
    public void handlePurchaseResult_alreadyOwned_marksPremium() {
        FakeStore store = new FakeStore();
        FakeView view = new FakeView();
        PaymentPresenter p = new PaymentPresenter(view, store);

        p.handlePurchaseResult(7, false, false);

        assertTrue(store.premiumMarked);
        assertTrue(view.alreadyOwned);
    }

    @Test
    public void handlePurchaseResult_paymentFailed_showsFailure() {
        FakeStore store = new FakeStore();
        FakeView view = new FakeView();
        PaymentPresenter p = new PaymentPresenter(view, store);

        p.handlePurchaseResult(3, false, false);

        assertFalse(store.premiumMarked);
        assertTrue(view.failed);
    }

    @Test
    public void handleBillingSetupResult_failed_showsStartupFailed() {
        FakeStore store = new FakeStore();
        FakeView view = new FakeView();
        PaymentPresenter p = new PaymentPresenter(view, store);

        p.handleBillingSetupResult(3);

        assertTrue(view.startupFailed);
    }

    @Test
    public void handleServiceDisconnected_showsFailure() {
        FakeView view = new FakeView();
        FakeStore store = new FakeStore();
        PaymentPresenter p = new PaymentPresenter(view, store);

        p.handleServiceDisconnected();

        assertTrue(view.failed);
    }
}
