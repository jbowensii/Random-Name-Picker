package com.randomappsinc.studentpicker.common;

import android.content.Intent;

import com.randomappsinc.studentpicker.init.MyApplication;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class StandardActivityRobolectricTest {

    @Test
    public void finish_callsFinish() {
        ActivityController<StandardActivity> controller =
                Robolectric.buildActivity(StandardActivity.class);
        StandardActivity activity = controller.create().start().resume().visible().get();

        assertNotNull(activity);
        activity.finish();
        assertTrue(activity.isFinishing());

        controller.pause().stop().destroy();
    }
}
