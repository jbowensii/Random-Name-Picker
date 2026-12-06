package com.randomappsinc.studentpicker.photo;

import android.content.Context;
import android.net.Uri;

import com.randomappsinc.studentpicker.init.MyApplication;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import java.io.File;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class PictureUtilsRobolectricTest {

    @Test
    public void createImageFile_createsValidFile() {
        Context context = RuntimeEnvironment.application;
        File file = PictureUtils.createImageFile(context);
        assertNotNull(file);
        assertTrue(file.getName().startsWith("RANDOM_NAME_PICKER_"));
        assertTrue(file.getName().endsWith(".jpg"));
    }

    @Test
    public void deleteFileWithUri_handlesNullSafely() {
        Context context = RuntimeEnvironment.application;
        // Should not throw
        PictureUtils.deleteFileWithUri(null, null);
        PictureUtils.deleteFileWithUri(context, null);
        PictureUtils.deleteFileWithUri(null, Uri.parse("content://fake/path"));
    }
}
