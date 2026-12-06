package com.randomappsinc.studentpicker.home;

import android.content.Intent;
import android.view.View;

import com.randomappsinc.studentpicker.R;
import com.randomappsinc.studentpicker.database.DataSource;
import com.randomappsinc.studentpicker.init.MyApplication;
import com.randomappsinc.studentpicker.models.ListDO;
import com.randomappsinc.studentpicker.views.BottomNavigationView;

import org.junit.Before;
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
public class HomeActivityRobolectricTest {

    private DataSource dataSource;

    @Before
    public void setUp() {
        dataSource = new DataSource(RuntimeEnvironment.application);
        dataSource.addNameList("Home List 1");
    }

    @Test
    public void onCreate_loadsNavigationAndFragments() {
        ActivityController<HomeActivity> controller =
                Robolectric.buildActivity(HomeActivity.class);
        HomeActivity activity = controller.create().start().resume().visible().get();

        assertNotNull(activity);
        BottomNavigationView nav = activity.findViewById(R.id.bottom_navigation);
        assertNotNull(nav);

        // Verify bottom sheet exists
        View bottomSheet = activity.findViewById(R.id.bottom_sheet);
        assertNotNull(bottomSheet);

        controller.pause().stop().destroy();
    }
}
