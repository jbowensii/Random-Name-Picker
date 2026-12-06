package com.randomappsinc.studentpicker.presentation;

import android.content.Intent;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.randomappsinc.studentpicker.R;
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

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class PresentationActivityRobolectricTest {

    private DataSource dataSource;
    private int listId;

    @Before
    public void setUp() {
        dataSource = new DataSource(RuntimeEnvironment.application);
        ListDO list = dataSource.addNameList("Presentation Test List");
        listId = list.getId();
        dataSource.addNames("Alice", 1, listId);
        dataSource.addNames("Bob", 1, listId);
    }

    @Test
    public void onCreate_loadsPresentationView() {
        Intent intent = new Intent(RuntimeEnvironment.application, PresentationActivity.class);
        intent.putExtra(PresentationActivity.LIST_ID_KEY, listId);

        ActivityController<PresentationActivity> controller =
                Robolectric.buildActivity(PresentationActivity.class, intent);
        PresentationActivity activity = controller.create().start().resume().visible().get();

        assertNotNull(activity);
        TextView header = activity.findViewById(R.id.header);
        assertNotNull(header);

        RecyclerView namesList = activity.findViewById(R.id.names_list);
        assertNotNull(namesList);

        controller.pause().stop().destroy();
    }
}
