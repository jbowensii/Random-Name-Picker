package com.randomappsinc.studentpicker.importdata;

import android.content.Intent;
import android.net.Uri;
import android.widget.EditText;

import com.randomappsinc.studentpicker.R;
import com.randomappsinc.studentpicker.common.Constants;
import com.randomappsinc.studentpicker.database.DataSource;
import com.randomappsinc.studentpicker.init.MyApplication;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertNotNull;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class ImportFromFileActivityRobolectricTest {

    @Test
    public void onCreate_loadsViews() {
        Intent intent = new Intent(RuntimeEnvironment.application, ImportFromFileActivity.class);
        intent.putExtra(Constants.FILE_URI_KEY, Uri.parse("file:///fake.csv").toString());
        intent.putExtra(ImportFromFileActivity.FILE_TYPE, FileImportType.TEXT);

        ActivityController<ImportFromFileActivity> controller =
                Robolectric.buildActivity(ImportFromFileActivity.class, intent);
        ImportFromFileActivity activity = controller.create().start().resume().visible().get();

        assertNotNull(activity);
        EditText listName = activity.findViewById(R.id.list_name);
        assertNotNull(listName);
        EditText namesInput = activity.findViewById(R.id.names);
        assertNotNull(namesInput);

        controller.pause().stop().destroy();
    }
}
