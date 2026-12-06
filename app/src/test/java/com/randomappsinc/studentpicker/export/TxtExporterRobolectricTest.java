package com.randomappsinc.studentpicker.export;

import android.content.Context;
import android.net.Uri;

import com.randomappsinc.studentpicker.database.DataSource;
import com.randomappsinc.studentpicker.init.MyApplication;
import com.randomappsinc.studentpicker.models.ListDO;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class TxtExporterRobolectricTest {

    private DataSource dataSource;
    private int listId;

    @Before
    public void setUp() {
        dataSource = new DataSource(RuntimeEnvironment.application);
        ListDO list = dataSource.addNameList("Export TXT Test List");
        listId = list.getId();
        dataSource.addNames("Alice Smith", 1, listId);
        dataSource.addNames("Bob Jones", 2, listId);
    }

    @Test
    public void turnListIntoTxt_createsValidFile() throws InterruptedException {
        Context context = RuntimeEnvironment.application;
        CountDownLatch latch = new CountDownLatch(1);
        final Uri[] result = new Uri[1];
        final Throwable[] exception = new Throwable[1];

        TxtExporter exporter = new TxtExporter(new TxtExporter.Listener() {
            @Override
            public void onTxtFileCreated(Uri fileUri) {
                result[0] = fileUri;
                latch.countDown();
            }

            @Override
            public void onTxtExportFailed() {
                latch.countDown();
            }
        });

        exporter.turnListIntoTxt(listId, context);
        boolean success = latch.await(30, TimeUnit.SECONDS);
        if (exception[0] != null) {
            throw new AssertionError("Export threw exception", exception[0]);
        }
        assertTrue("Export task did not complete within 30 seconds", success);
        assertNotNull(result[0]);
    }
}
