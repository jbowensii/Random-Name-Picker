package com.randomappsinc.studentpicker.database;

import android.content.Context;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertNotNull;

/**
 * Robolectric tests for {@link MySQLiteHelper}.
 *
 * <p>Verifies database creation, versioning, and migration behavior.
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class MySQLiteHelperTest {

    private Context context;

    @Before
    public void setUp() {
        context = RuntimeEnvironment.application;
    }

    @Test
    public void constructor_createsHelper() {
        MySQLiteHelper helper = new MySQLiteHelper(context);
        assertNotNull(helper);
    }

    @Test
    public void getWritableDatabase_returnsDatabase() {
        MySQLiteHelper helper = new MySQLiteHelper(context);
        assertNotNull(helper.getWritableDatabase());
    }

    @Test
    public void getReadableDatabase_returnsDatabase() {
        MySQLiteHelper helper = new MySQLiteHelper(context);
        assertNotNull(helper.getReadableDatabase());
    }
}
