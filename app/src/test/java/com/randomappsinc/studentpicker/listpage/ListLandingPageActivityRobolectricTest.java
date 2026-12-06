package com.randomappsinc.studentpicker.listpage;

import android.content.Intent;

import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.randomappsinc.studentpicker.R;
import com.randomappsinc.studentpicker.common.Constants;
import com.randomappsinc.studentpicker.database.DataSource;
import com.randomappsinc.studentpicker.init.MyApplication;
import com.randomappsinc.studentpicker.models.ListDO;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class ListLandingPageActivityRobolectricTest {

    private DataSource dataSource;
    private int listId;

    @Before
    public void setUp() {
        dataSource = new DataSource(RuntimeEnvironment.application);
        ListDO list = dataSource.addNameList("Landing Page List");
        listId = list.getId();
    }

    @Test
    public void onCreate_setsUpTabsAndPager() {
        Intent intent = new Intent(RuntimeEnvironment.application, ListLandingPageActivity.class);
        intent.putExtra(Constants.LIST_ID_KEY, listId);

        ActivityController<ListLandingPageActivity> controller =
                Robolectric.buildActivity(ListLandingPageActivity.class, intent);
        ListLandingPageActivity activity = controller.create().start().resume().visible().get();

        assertNotNull(activity);
        assertEquals("Landing Page List", activity.getTitle().toString());

        ViewPager2 pager = activity.findViewById(R.id.name_list_pager);
        assertNotNull(pager);
        assertNotNull(pager.getAdapter());
        assertEquals(3, pager.getAdapter().getItemCount());

        TabLayout tabs = activity.findViewById(R.id.name_list_tabs);
        assertNotNull(tabs);

        controller.pause().stop().destroy();
    }
}
