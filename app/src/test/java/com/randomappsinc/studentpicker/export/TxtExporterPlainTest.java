package com.randomappsinc.studentpicker.export;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class TxtExporterPlainTest {

    @Test
    public void classExists() {
        assertNotNull(TxtExporter.class);
    }

    @Test
    public void listener_interface_hasMethods() throws Exception {
        assertNotNull(TxtExporter.Listener.class.getDeclaredMethod("onTxtFileCreated", android.net.Uri.class));
        assertNotNull(TxtExporter.Listener.class.getDeclaredMethod("onTxtExportFailed"));
    }
}
