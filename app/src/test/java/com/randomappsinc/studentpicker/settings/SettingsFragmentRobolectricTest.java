package com.randomappsinc.studentpicker.settings;

import androidx.fragment.app.FragmentActivity;

import com.randomappsinc.studentpicker.R;
import com.randomappsinc.studentpicker.init.MyApplication;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertNotNull;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class SettingsFragmentRobolectricTest {

    @Test
    public void onActivityCreated_setsUpAdapter() {
        FragmentActivity activity = Robolectric.buildActivity(FragmentActivity.class)
                .create().start().resume().visible().get();

        SettingsFragment fragment = new SettingsFragment();
        activity.getSupportFragmentManager().beginTransaction()
                .add(fragment, "settings")
                .commitNow();

        assertNotNull(fragment.getView());
        assertNotNull(fragment.getView().findViewById(R.id.settings_options));
    }
}
