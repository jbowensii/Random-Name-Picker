package com.randomappsinc.studentpicker.init;

import android.content.Intent;

import com.randomappsinc.studentpicker.home.HomeActivity;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.Shadows;
import org.robolectric.annotation.Config;
import org.robolectric.shadows.ShadowActivity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class SplashActivityRobolectricTest {

    @Test
    public void onCreate_startsHomeActivityAndFinishes() {
        Intent intent = new Intent(RuntimeEnvironment.application, SplashActivity.class);
        SplashActivity activity = Robolectric.buildActivity(SplashActivity.class, intent).create().get();

        ShadowActivity shadowActivity = Shadows.shadowOf(activity);
        assertTrue(activity.isFinishing());

        Intent nextIntent = shadowActivity.getNextStartedActivity();
        assertEquals(HomeActivity.class.getName(), nextIntent.getComponent().getClassName());
    }
}
