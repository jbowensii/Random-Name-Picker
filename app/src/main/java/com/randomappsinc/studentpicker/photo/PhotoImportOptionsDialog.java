package com.randomappsinc.studentpicker.photo;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;

import androidx.annotation.Nullable;

import com.afollestad.materialdialogs.MaterialDialog;
import com.randomappsinc.studentpicker.R;
import com.randomappsinc.studentpicker.models.NameDO;
import com.randomappsinc.studentpicker.premium.PremiumFeatureOpener;

/**
 * Displays the bottom-sheet style dialog that lets the user import, view, or remove a
 * name's attached photo.
 *
 * <p>Premium-gating behavior (issue #156): when the user is on the free version, the dialog
 * still appears — but every item that requires premium is prefixed with "[PREMIUM]". Tapping
 * a premium item opens the BuyPremium upsell flow instead of performing the action. This way
 * free users can see which features exist and what they'd unlock by upgrading.
 *
 * <p>The dialog holds no long-lived references to its delegate (cleared via {@link
 * #cleanUp()}) so it can be safely garbage-collected after dismissal.
 */
public class PhotoImportOptionsDialog {

    public interface Delegate {
        void viewImage(NameDO nameDO);

        void addWithGallery();

        void addWithCamera();

        void removeImage(NameDO nameDO);
    }

    private Context context;
    private @Nullable MaterialDialog removeImageDialog;
    private Delegate delegate;
    private boolean premiumLocked;

    public PhotoImportOptionsDialog(Context context, Delegate delegate) {
        this.context = context;
        this.delegate = delegate;
    }

    private Activity getActivity() {
        return context instanceof Activity ? (Activity) context : null;
    }

    /**
     * Shows the photo options dialog for {@code nameDO}.
     *
     * <p>When premium is locked, {@code photo_import_options_*_premium} string arrays are used
     * instead of the plain ones. Premium items route their click to {@link
     * PremiumFeatureOpener#openFeature(int, Activity, Delegate)} so the user lands on the
     * BuyPremium screen. Non-premium items (view/remove image when already uploaded) behave
     * normally.
     */
    public void showPhotoOptions(NameDO nameDO) {
        boolean imageAlreadyUploaded = !TextUtils.isEmpty(nameDO.getPhotoUri());

        MaterialDialog.Builder builder = new MaterialDialog.Builder(context)
                .title(R.string.photo_options_dialog_title)
                .positiveText(R.string.cancel);

        if (imageAlreadyUploaded) {
            builder.items(premiumLocked
                            ? R.array.photo_import_options_with_upload_premium
                            : R.array.photo_import_options_with_upload)
                    .itemsCallback((dialog, itemView, position, text) -> {
                        if (premiumLocked && position != 0) {
                            // Premium-locked items: only index 0 (View image) is free on this list.
                            openPremiumFeature(R.string.attaching_image_to_names);
                            return;
                        }
                        switch (position) {
                            case 0:
                                delegate.viewImage(nameDO);
                                break;
                            case 1:
                                delegate.addWithGallery();
                                break;
                            case 2:
                                delegate.addWithCamera();
                                break;
                            case 3:
                                showImageDeletionDialog(nameDO);
                                break;
                        }
                    });
        } else {
            builder.items(premiumLocked
                            ? R.array.photo_import_options_without_upload_premium
                            : R.array.photo_import_options_without_upload)
                    .itemsCallback((dialog, itemView, position, text) -> {
                        if (premiumLocked) {
                            // All import/camera items are premium-locked when no image exists.
                            openPremiumFeature(R.string.attaching_image_to_names);
                            return;
                        }
                        switch (position) {
                            case 0:
                                delegate.addWithGallery();
                                break;
                            case 1:
                                delegate.addWithCamera();
                                break;
                        }
                    });
        }

        builder.show();
    }

    /** Starts the premium upsell flow for the given feature name. */
    private void openPremiumFeature(@androidx.annotation.StringRes int featureNameId) {
        PremiumFeatureOpener.openFeature(featureNameId, getActivity(), () -> {
            // Delegate is a no-op here: BuyPremiumActivity is started inside openFeature.
        });
    }

    public void showImageDeletionDialog(NameDO nameDO) {
        if (removeImageDialog == null) {
            removeImageDialog = new MaterialDialog.Builder(context)
                    .title(R.string.confirm_image_removal_dialog_title)
                    .content(R.string.confirm_image_removal_dialog_body)
                    .positiveText(R.string.yes)
                    .onPositive((dialog, which) -> delegate.removeImage(nameDO))
                    .negativeText(R.string.no)
                    .build();
        }
        String nameWithQuotes = "\"" + nameDO.getName() + "\"";
        removeImageDialog.setContent(context.getString(R.string.confirm_image_removal_dialog_body, nameWithQuotes));
        removeImageDialog.show();
    }

    public void cleanUp() {
        context = null;
        delegate = null;
    }

    /** Called by {@link EditNameListActivity} after checking premium status. */
    public void setPremiumLocked(boolean premiumLocked) {
        this.premiumLocked = premiumLocked;
    }
}
