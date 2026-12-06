package com.randomappsinc.studentpicker.photo;

import com.randomappsinc.studentpicker.models.NameDO;

/**
 * Pure-Java presenter for photo attachment and premium check logic.
 */
public class PhotoPresenter {

    public interface View {
        void openCamera();
        void openGallery();
        void showPremiumRequired();
        void showPhotoRemoved(NameDO nameDO);
    }

    private final View view;
    private final boolean isPremiumUser;

    public PhotoPresenter(View view, boolean isPremiumUser) {
        this.view = view;
        this.isPremiumUser = isPremiumUser;
    }

    public boolean isPremiumUser() {
        return isPremiumUser;
    }

    public void onCameraTapped() {
        if (!isPremiumUser) {
            view.showPremiumRequired();
            return;
        }
        view.openCamera();
    }

    public void onGalleryTapped() {
        if (!isPremiumUser) {
            view.showPremiumRequired();
            return;
        }
        view.openGallery();
    }

    public void onRemovePhotoTapped(NameDO nameDO) {
        if (nameDO != null) {
            nameDO.setPhotoUri("");
            view.showPhotoRemoved(nameDO);
        }
    }
}
