package com.randomappsinc.studentpicker.editing;

import android.content.Intent;
import android.widget.AutoCompleteTextView;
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
public class EditNameListActivityRobolectricTest {

    private DataSource dataSource;
    private int listId;

    @Before
    public void setUp() {
        dataSource = new DataSource(RuntimeEnvironment.application);
        ListDO list = dataSource.addNameList("Edit Test List");
        listId = list.getId();
        dataSource.addNames("Alice", 1, listId);
    }

    @Test
    public void onCreate_loadsListAndViews() {
        Intent intent = new Intent(RuntimeEnvironment.application, EditNameListActivity.class);
        intent.putExtra(Constants.LIST_ID_KEY, listId);

        ActivityController<EditNameListActivity> controller =
                Robolectric.buildActivity(EditNameListActivity.class, intent);
        EditNameListActivity activity = controller.create().start().resume().visible().get();

        assertNotNull(activity);
        assertEquals("Edit Test List", activity.getTitle().toString());

        RecyclerView namesList = activity.findViewById(R.id.content_list);
        assertNotNull(namesList);
        assertNotNull(namesList.getAdapter());
        assertEquals(1, namesList.getAdapter().getItemCount());

        controller.pause().stop().destroy();
    }

    @Test
    public void addItem_addsNameToDatabaseAndAdapter() {
        Intent intent = new Intent(RuntimeEnvironment.application, EditNameListActivity.class);
        intent.putExtra(Constants.LIST_ID_KEY, listId);

        ActivityController<EditNameListActivity> controller =
                Robolectric.buildActivity(EditNameListActivity.class, intent);
        EditNameListActivity activity = controller.create().start().resume().visible().get();

        AutoCompleteTextView input = activity.findViewById(R.id.item_name_input);
        input.setText("Bob");
        activity.findViewById(R.id.add_item).performClick();

        assertEquals(2, dataSource.getNamesInList(listId).size());
        assertEquals("", input.getText().toString());

        controller.pause().stop().destroy();
    }
}
