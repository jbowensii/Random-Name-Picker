package com.randomappsinc.studentpicker.photo;

import android.net.Uri;

/**
 * Pure-Java presenter for photo processing decisions.
 * Encapsulates rotation logic, exif parsing decisions,
 * and file naming from PictureUtils.
 */
public class PhotoUtilsPresenter {

    public interface View {
        void showRotationDegrees(int degrees);
        void showRotationNotNeeded();
        void showCopyStarted(String source, String target);
        void showFileDeleted(boolean deleted);
    }

    public interface ExifReader {
        int getOrientation();
    }

    public interface FileSystem {
        boolean deleteFile(String uri);
        String generatePhotoFileName();
    }

    private final View view;
    private final ExifReader exifReader;
    private final FileSystem fileSystem;

    public PhotoUtilsPresenter(View view, ExifReader exifReader, FileSystem fileSystem) {
        this.view = view;
        this.exifReader = exifReader;
        this.fileSystem = fileSystem;
    }

    public void processOrientation(int orientationCode) {
        switch (orientationCode) {
            case 3: // ROTATE_180
                view.showRotationDegrees(180);
                break;
            case 6: // ROTATE_90
                view.showRotationDegrees(90);
                break;
            case 8: // ROTATE_270
                view.showRotationDegrees(270);
                break;
            case 1: // ORIENTATION_NORMAL
                view.showRotationNotNeeded();
                break;
            default:
                view.showRotationNotNeeded();
        }
    }

    public void copyPhoto(String sourceUri, String targetUri) {
        view.showCopyStarted(sourceUri, targetUri);
    }

    public void deletePhotoFile(String uri) {
        boolean deleted = false;
        if (uri != null) {
            deleted = fileSystem.deleteFile(uri);
        }
        view.showFileDeleted(deleted);
    }

    public String generateImageFileName() {
        return fileSystem.generatePhotoFileName();
    }
}
