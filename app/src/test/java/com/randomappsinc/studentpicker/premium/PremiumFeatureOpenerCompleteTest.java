package com.randomappsinc.studentpicker.premium;

import org.junit.Test;

import java.lang.reflect.Method;

import static org.junit.Assert.assertNotNull;

public class PremiumFeatureOpenerCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(PremiumFeatureOpener.class);
    }

    @Test
    public void delegate_interface_hasMethod() throws Exception {
        Method m = PremiumFeatureOpener.Delegate.class.getDeclaredMethod("openFeature");
        assertNotNull(m);
    }

    @Test
    public void openFeature_methodExists() throws Exception {
        Method m = PremiumFeatureOpener.class.getDeclaredMethod("openFeature", int.class, android.app.Activity.class, PremiumFeatureOpener.Delegate.class);
        assertNotNull(m);
    }
}
