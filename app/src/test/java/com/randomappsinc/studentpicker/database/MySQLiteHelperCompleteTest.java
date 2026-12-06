package com.randomappsinc.studentpicker.database;

import android.content.Context;

import com.randomappsinc.studentpicker.init.MyApplication;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertNotNull;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class MySQLiteHelperCompleteTest {

    @Test
    public void constructor_createsHelper() {
        MySQLiteHelper helper = new MySQLiteHelper(RuntimeEnvironment.application);
        assertNotNull(helper);
    }

    @Test
    public void getWritableDatabase_returnsDatabase() {
        MySQLiteHelper helper = new MySQLiteHelper(RuntimeEnvironment.application);
        assertNotNull(helper.getWritableDatabase());
    }

    @Test
    public void getReadableDatabase_returnsDatabase() {
        MySQLiteHelper helper = new MySQLiteHelper(RuntimeEnvironment.application);
        assertNotNull(helper.getReadableDatabase());
    }

    @Test
    public void addGroupColumns_withNullDb_opensOwnHandle() {
        MySQLiteHelper helper = new MySQLiteHelper(RuntimeEnvironment.application);
        helper.addGroupColumns();
    }
}
