package com.randomappsinc.studentpicker.photo;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PhotoUtilsPresenterTest {

    private static class FakeExif implements PhotoUtilsPresenter.ExifReader {
        int orientation;
        @Override
        public int getOrientation() { return orientation; }
    }

    private static class FakeFileSystem implements PhotoUtilsPresenter.FileSystem {
        boolean deleteResult = false;
        String deletedUri = null;
        String fileName = "RANDOM_NAME_PICKER_20261206.jpg";
        @Override
        public boolean deleteFile(String uri) {
            deletedUri = uri;
            return deleteResult;
        }
        @Override
        public String generatePhotoFileName() {
            return fileName;
        }
    }

    private static class FakeView implements PhotoUtilsPresenter.View {
        int lastDegrees = -1;
        boolean notNeededShown = false;
        String copySource = null;
        String copyTarget = null;
        boolean fileDeletedShown = false;
        boolean deleteResult = false;

        @Override
        public void showRotationDegrees(int degrees) { lastDegrees = degrees; }

        @Override
        public void showRotationNotNeeded() { notNeededShown = true; }

        @Override
        public void showCopyStarted(String source, String target) {
            copySource = source;
            copyTarget = target;
        }

        @Override
        public void showFileDeleted(boolean deleted) {
            fileDeletedShown = true;
            deleteResult = deleted;
        }
    }

    @Test
    public void processOrientation_rotate90_shows90() {
        FakeExif exif = new FakeExif();
        exif.orientation = 6;
        FakeView view = new FakeView();
        FakeFileSystem fs = new FakeFileSystem();
        PhotoUtilsPresenter p = new PhotoUtilsPresenter(view, exif, fs);
        p.processOrientation(exif.getOrientation());
        assertEquals(90, view.lastDegrees);
    }

    @Test
    public void processOrientation_normal_showsNotNeeded() {
        FakeExif exif = new FakeExif();
        exif.orientation = 1;
        FakeView view = new FakeView();
        FakeFileSystem fs = new FakeFileSystem();
        PhotoUtilsPresenter p = new PhotoUtilsPresenter(view, exif, fs);
        p.processOrientation(exif.getOrientation());
        assertTrue(view.notNeededShown);
    }

    @Test
    public void deletePhotoFile_withUri_deletes() {
        FakeExif exif = new FakeExif();
        FakeView view = new FakeView();
        FakeFileSystem fs = new FakeFileSystem();
        fs.deleteResult = true;
        PhotoUtilsPresenter p = new PhotoUtilsPresenter(view, exif, fs);
        p.deletePhotoFile("content://photo.jpg");
        assertTrue(view.fileDeletedShown);
        assertTrue(view.deleteResult);
        assertEquals("content://photo.jpg", fs.deletedUri);
    }

    @Test
    public void deletePhotoFile_nullUri_noOp() {
        FakeExif exif = new FakeExif();
        FakeView view = new FakeView();
        FakeFileSystem fs = new FakeFileSystem();
        fs.deleteResult = true;
        PhotoUtilsPresenter p = new PhotoUtilsPresenter(view, exif, fs);
        p.deletePhotoFile(null);

        // showFileDeleted IS called (with false), but fs.deleteFile is not called
        assertTrue(view.fileDeletedShown);
        assertFalse(view.deleteResult);
        assertEquals(null, fs.deletedUri);
    }
}
