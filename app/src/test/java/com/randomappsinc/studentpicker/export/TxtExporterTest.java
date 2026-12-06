package com.randomappsinc.studentpicker.export;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

/**
 * Unit tests for {@link TxtExporter}.
 */
public class TxtExporterTest {

    @Test
    public void listener_interface_hasTwoMethods() throws Exception {
        assertNotNull(TxtExporter.Listener.class.getDeclaredMethod("onTxtFileCreated", android.net.Uri.class));
        assertNotNull(TxtExporter.Listener.class.getDeclaredMethod("onTxtExportFailed"));
    }

    @Test
    public void constructor_createsInstance() {
        TxtExporter.Listener listener = new TxtExporter.Listener() {
            @Override public void onTxtFileCreated(android.net.Uri fileUri) {}
            @Override public void onTxtExportFailed() {}
        };
        TxtExporter exporter = new TxtExporter(listener);
        assertNotNull(exporter);
    }

    @Test
    public void turnListIntoTxt_methodExists() throws Exception {
        assertNotNull(TxtExporter.class.getDeclaredMethod(
            "turnListIntoTxt", int.class, android.content.Context.class));
    }
}
