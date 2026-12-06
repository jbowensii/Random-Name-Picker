package com.randomappsinc.studentpicker.choosing;

import android.content.Intent;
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
public class NameChoosingActivityRobolectricTest {

    private DataSource dataSource;
    private int listId;

    @Before
    public void setUp() {
        dataSource = new DataSource(RuntimeEnvironment.application);
        ListDO list = dataSource.addNameList("Robolectric Test List");
        listId = list.getId();
        dataSource.addNames("Alice", 1, listId);
        dataSource.addNames("Bob", 1, listId);
    }

    @Test
    public void onCreate_loadsListAndDisplaysNames() {
        Intent intent = new Intent(RuntimeEnvironment.application, NameChoosingActivity.class);
        intent.putExtra(Constants.LIST_ID_KEY, listId);

        ActivityController<NameChoosingActivity> controller =
                Robolectric.buildActivity(NameChoosingActivity.class, intent);
        NameChoosingActivity activity = controller.create().start().resume().visible().get();

        assertNotNull(activity);
        assertEquals("Robolectric Test List", activity.getTitle().toString());

        TextView numNames = activity.findViewById(R.id.num_names);
        assertNotNull(numNames);
        assertTrue(numNames.getText().toString().contains("2"));

        RecyclerView namesList = activity.findViewById(R.id.names_list);
        assertNotNull(namesList);
        assertNotNull(namesList.getAdapter());
        assertEquals(2, namesList.getAdapter().getItemCount());

        controller.pause().stop().destroy();
    }

    @Test
    public void choose_picksNameAndShowsChoices() {
        Intent intent = new Intent(RuntimeEnvironment.application, NameChoosingActivity.class);
        intent.putExtra(Constants.LIST_ID_KEY, listId);

        ActivityController<NameChoosingActivity> controller =
                Robolectric.buildActivity(NameChoosingActivity.class, intent);
        NameChoosingActivity activity = controller.create().start().resume().visible().get();

        activity.choose();

        // Choosing without replacement by default reduces available count
        assertEquals(1, activity.getChoosingStateListInfo().getNumInstances());

        controller.pause().stop().destroy();
    }
}
