package com.randomappsinc.studentpicker.export;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

/**
 * Unit tests for {@link CsvExporter}.
 *
 * <p>CsvExporter uses Android Context, FileProvider, and HandlerThread. This test verifies
 * the class structure, listener interface, and constructor behavior. Full integration testing
 * requires device/emulator testing with real file system access.
 */
public class CsvExporterTest {

    @Test
    public void listener_interface_hasTwoMethods() {
        try {
            assertNotNull(CsvExporter.Listener.class.getDeclaredMethod("onCsvFileCreated", android.net.Uri.class));
            assertNotNull(CsvExporter.Listener.class.getDeclaredMethod("onCsvExportFailed"));
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void constructor_createsInstance() {
        CsvExporter.Listener listener = new CsvExporter.Listener() {
            @Override public void onCsvFileCreated(android.net.Uri fileUri) {}
            @Override public void onCsvExportFailed() {}
        };
        CsvExporter exporter = new CsvExporter(listener);
        assertNotNull(exporter);
    }

    @Test
    public void turnListIntoCsv_methodExists() throws Exception {
        assertNotNull(CsvExporter.class.getDeclaredMethod(
            "turnListIntoCsv", int.class, android.content.Context.class));
    }
}
