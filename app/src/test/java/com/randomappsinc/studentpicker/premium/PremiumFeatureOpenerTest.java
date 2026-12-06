package com.randomappsinc.studentpicker.premium;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class PremiumFeatureOpenerTest {

    @Test
    public void classExists() {
        assertNotNull(PremiumFeatureOpener.class);
    }

    @Test
    public void delegate_interface_hasOpenFeatureMethod() throws Exception {
        assertNotNull(PremiumFeatureOpener.Delegate.class.getDeclaredMethod("openFeature"));
    }

    @Test
    public void openFeature_methodExists() throws Exception {
        assertNotNull(PremiumFeatureOpener.class.getDeclaredMethod(
            "openFeature", int.class, android.app.Activity.class,
            PremiumFeatureOpener.Delegate.class));
    }
}
