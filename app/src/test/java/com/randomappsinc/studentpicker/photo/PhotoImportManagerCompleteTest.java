package com.randomappsinc.studentpicker.photo;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class PhotoImportManagerCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(PhotoImportManager.class);
    }

    @Test
    public void listener_interface_hasMethods() throws Exception {
        assertNotNull(PhotoImportManager.Listener.class.getDeclaredMethod("onAddPhotoFailure"));
        assertNotNull(PhotoImportManager.Listener.class.getDeclaredMethod("onAddPhotoSuccess", android.net.Uri.class));
    }
}
