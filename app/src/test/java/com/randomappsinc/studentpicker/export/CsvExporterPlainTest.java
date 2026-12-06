package com.randomappsinc.studentpicker.export;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class CsvExporterPlainTest {

    @Test
    public void classExists() {
        assertNotNull(CsvExporter.class);
    }

    @Test
    public void listener_interface_hasMethods() throws Exception {
        assertNotNull(CsvExporter.Listener.class.getDeclaredMethod("onCsvFileCreated", android.net.Uri.class));
        assertNotNull(CsvExporter.Listener.class.getDeclaredMethod("onCsvExportFailed"));
    }
}
