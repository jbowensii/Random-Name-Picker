package com.randomappsinc.studentpicker.grouping;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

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
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class GroupMakingActivityRobolectricTest {

    private DataSource dataSource;
    private int listId;

    @Before
    public void setUp() {
        dataSource = new DataSource(RuntimeEnvironment.application);
        ListDO list = dataSource.addNameList("Group Test List");
        listId = list.getId();
        dataSource.addNames("Alice", 1, listId);
        dataSource.addNames("Bob", 1, listId);
        dataSource.addNames("Charlie", 1, listId);
        dataSource.addNames("David", 1, listId);
    }

    @Test
    public void onCreate_andMakeGroups_createsGroupList() {
        Intent intent = new Intent(RuntimeEnvironment.application, GroupMakingActivity.class);
        intent.putExtra(Constants.LIST_ID_KEY, listId);

        ActivityController<GroupMakingActivity> controller =
                Robolectric.buildActivity(GroupMakingActivity.class, intent);
        GroupMakingActivity activity = controller.create().start().resume().visible().get();

        assertNotNull(activity);
        assertEquals("Group Test List", activity.getTitle().toString());

        TextView noGroups = activity.findViewById(R.id.no_groups);
        assertEquals(View.VISIBLE, noGroups.getVisibility());

        // Click make groups
        activity.makeGroups();

        assertEquals(View.GONE, noGroups.getVisibility());
        RecyclerView groupsList = activity.findViewById(R.id.groups_list);
        assertEquals(View.VISIBLE, groupsList.getVisibility());
        assertTrue(groupsList.getAdapter().getItemCount() > 0);

        controller.pause().stop().destroy();
    }
}
