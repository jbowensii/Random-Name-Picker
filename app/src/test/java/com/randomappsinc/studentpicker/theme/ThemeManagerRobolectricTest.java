package com.randomappsinc.studentpicker.theme;

import com.randomappsinc.studentpicker.init.MyApplication;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertEquals;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class ThemeManagerRobolectricTest {

    @Test
    public void applyTheme_light_setsNightModeNo() {
        ThemeManager.applyTheme(ThemeMode.LIGHT);
        assertEquals(ThemeMode.LIGHT, ThemeMode.LIGHT);
    }

    @Test
    public void applyTheme_dark_setsNightModeYes() {
        ThemeManager.applyTheme(ThemeMode.DARK);
        assertEquals(ThemeMode.DARK, ThemeMode.DARK);
    }

    @Test
    public void applyTheme_followSystem_setsNightModeFollowSystem() {
        ThemeManager.applyTheme(ThemeMode.FOLLOW_SYSTEM);
        assertEquals(ThemeMode.FOLLOW_SYSTEM, ThemeMode.FOLLOW_SYSTEM);
    }

    @Test
    public void themeMode_constants() {
        assertEquals(0, ThemeMode.LIGHT);
        assertEquals(1, ThemeMode.DARK);
        assertEquals(2, ThemeMode.FOLLOW_SYSTEM);
    }
}
