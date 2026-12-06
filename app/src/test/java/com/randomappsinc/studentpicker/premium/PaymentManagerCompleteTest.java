package com.randomappsinc.studentpicker.premium;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class PaymentManagerCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(PaymentManager.class);
    }

    @Test
    public void listener_interface_hasMethods() throws Exception {
        assertNotNull(PaymentManager.Listener.class.getDeclaredMethod("onPremiumPurchaseSuccessful"));
        assertNotNull(PaymentManager.Listener.class.getDeclaredMethod("onPremiumAlreadyOwned"));
        assertNotNull(PaymentManager.Listener.class.getDeclaredMethod("onPaymentFailed"));
        assertNotNull(PaymentManager.Listener.class.getDeclaredMethod("onStartupFailed"));
    }
}
