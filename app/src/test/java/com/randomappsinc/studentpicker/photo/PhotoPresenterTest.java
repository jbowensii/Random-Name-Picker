package com.randomappsinc.studentpicker.photo;

import com.randomappsinc.studentpicker.models.NameDO;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

public class PhotoPresenterTest {

    private static class FakeView implements PhotoPresenter.View {
        boolean cameraOpened = false;
        boolean galleryOpened = false;
        boolean premiumRequired = false;
        NameDO removedPhotoDO = null;

        @Override
        public void openCamera() { cameraOpened = true; }
        @Override
        public void openGallery() { galleryOpened = true; }
        @Override
        public void showPremiumRequired() { premiumRequired = true; }
        @Override
        public void showPhotoRemoved(NameDO nameDO) { removedPhotoDO = nameDO; }
    }

    @Test
    public void freeUser_cameraTapped_showsPremiumRequired() {
        FakeView view = new FakeView();
        PhotoPresenter presenter = new PhotoPresenter(view, false);
        presenter.onCameraTapped();

        assertTrue(view.premiumRequired);
        assertFalse(view.cameraOpened);
    }

    @Test
    public void premiumUser_cameraTapped_opensCamera() {
        FakeView view = new FakeView();
        PhotoPresenter presenter = new PhotoPresenter(view, true);
        presenter.onCameraTapped();

        assertTrue(view.cameraOpened);
        assertFalse(view.premiumRequired);
    }

    @Test
    public void premiumUser_galleryTapped_opensGallery() {
        FakeView view = new FakeView();
        PhotoPresenter presenter = new PhotoPresenter(view, true);
        presenter.onGalleryTapped();

        assertTrue(view.galleryOpened);
    }

    @Test
    public void removePhoto_clearsUri() {
        FakeView view = new FakeView();
        PhotoPresenter presenter = new PhotoPresenter(view, true);
        NameDO nameDO = new NameDO(1, "Test", 1, "content://photo.jpg");
        presenter.onRemovePhotoTapped(nameDO);

        assertEquals("", nameDO.getPhotoUri());
        assertEquals(nameDO, view.removedPhotoDO);
    }
}
