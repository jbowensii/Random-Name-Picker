package com.randomappsinc.studentpicker.utils;

import android.content.Context;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * Robolectric tests for {@link PreferencesManager}.
 *
 * <p>Tests SharedPreferences-backed settings using Robolectric's Application context.
 * Verifies all getter/setter round trips and default values.
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class PreferencesManagerTest {

    private Context context;
    private PreferencesManager prefs;

    @Before
    public void setUp() {
        context = RuntimeEnvironment.application;
        prefs = new PreferencesManager(context);
    }

    @Test
    public void appOpens_defaultsToZero_andIncrements() {
        assertEquals(0, prefs.getNumAppOpens());
        prefs.rememberNewAppOpen();
        assertEquals(1, prefs.getNumAppOpens());
        prefs.rememberNewAppOpen();
        assertEquals(2, prefs.getNumAppOpens());
    }

    @Test
    public void presentationTextSize_defaultAndRoundTrip() {
        assertEquals(6, prefs.getPresentationTextSize());
        prefs.setPresentationTextSize(12);
        assertEquals(12, prefs.getPresentationTextSize());
    }

    @Test
    public void presentationTextColor_defaultAndRoundTrip() {
        assertEquals(0, prefs.getPresentationTextColor(0));
        prefs.setPresentationTextColor(0xFF0000);
        assertEquals(0xFF0000, prefs.getPresentationTextColor(0));
    }

    @Test
    public void shakeEnabled_defaultFalseAndRoundTrip() {
        assertFalse(prefs.isShakeEnabled());
        prefs.setShakeEnabled(true);
        assertTrue(prefs.isShakeEnabled());
        prefs.setShakeEnabled(false);
        assertFalse(prefs.isShakeEnabled());
    }

    @Test
    public void backupUri_nullableRoundTrip() {
        assertNull(prefs.getBackupUri());
        prefs.setBackupUri("content://backup/uri");
        assertEquals("content://backup/uri", prefs.getBackupUri());
        prefs.setBackupUri(null);
        assertNull(prefs.getBackupUri());
    }

    @Test
    public void lastBackupTime_defaultZeroAndUpdates() {
        assertEquals(0, prefs.getLastBackupTime());
        prefs.updateLastBackupTime();
        long time = prefs.getLastBackupTime();
        assertTrue("lastBackupTime should be positive after update", time > 0);
    }

    @Test
    public void themeMode_defaultsToFollowSystem_andRoundTrip() {
        assertEquals(2, prefs.getThemeMode()); // FOLLOW_SYSTEM
        prefs.setThemeMode(0); // LIGHT
        assertEquals(0, prefs.getThemeMode());
        prefs.setThemeMode(1); // DARK
        assertEquals(1, prefs.getThemeMode());
    }

    @Test
    public void premiumAndTooltips() {
        assertTrue(prefs.isOnFreeVersion());
        prefs.onPremiumAcquired();
        assertFalse(prefs.isOnFreeVersion());
        assertFalse(prefs.hasSeenPremiumTooltip()); // first call: returns false, sets to true
        assertTrue(prefs.hasSeenPremiumTooltip());  // second call: returns true (flag now set)
        assertFalse(prefs.hasSeenBackupAndRestore());
        prefs.onBackupAndRestoreSeen(true);
        assertTrue(prefs.hasSeenBackupAndRestore());
    }
}
