package com.randomappsinc.studentpicker.photo;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class PhotoImportOptionsDialogCompleteTest {

    @Test
    public void classExists() {
        assertNotNull(PhotoImportOptionsDialog.class);
    }

    @Test
    public void delegate_interface_hasMethods() throws Exception {
        assertNotNull(PhotoImportOptionsDialog.Delegate.class.getDeclaredMethod("viewImage", com.randomappsinc.studentpicker.models.NameDO.class));
        assertNotNull(PhotoImportOptionsDialog.Delegate.class.getDeclaredMethod("addWithGallery"));
        assertNotNull(PhotoImportOptionsDialog.Delegate.class.getDeclaredMethod("addWithCamera"));
        assertNotNull(PhotoImportOptionsDialog.Delegate.class.getDeclaredMethod("removeImage", com.randomappsinc.studentpicker.models.NameDO.class));
    }
}
