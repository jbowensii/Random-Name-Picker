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
public class CsvExporterRobolectricTest {

    private DataSource dataSource;
    private int listId;

    @Before
    public void setUp() {
        dataSource = new DataSource(RuntimeEnvironment.application);
        ListDO list = dataSource.addNameList("Export CSV Test List");
        listId = list.getId();
        dataSource.addNames("Alice Smith", 1, listId);
        dataSource.addNames("Bob Jones", 2, listId);
    }

    @Test
    public void turnListIntoCsv_createsFileAndCallsListener() throws InterruptedException {
        Context context = RuntimeEnvironment.application;
        CountDownLatch latch = new CountDownLatch(1);
        final Uri[] result = new Uri[1];

        CsvExporter exporter = new CsvExporter(new CsvExporter.Listener() {
            @Override
            public void onCsvFileCreated(Uri fileUri) {
                result[0] = fileUri;
                latch.countDown();
            }

            @Override
            public void onCsvExportFailed() {
                latch.countDown();
            }
        });

        exporter.turnListIntoCsv(listId, context);
        boolean success = latch.await(30, TimeUnit.SECONDS);
        assertTrue("CSV export timed out", success);
        assertNotNull(result[0]);
    }
}
