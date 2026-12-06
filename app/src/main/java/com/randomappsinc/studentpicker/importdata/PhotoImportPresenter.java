package com.randomappsinc.studentpicker.importdata;

import java.util.ArrayList;
import java.util.List;

/**
 * Pure-Java presenter for photo import flow.
 * Handles file URI parsing, CSV/text line extraction,
 * and premium gating decisions for photo attachment.
 */
public class PhotoImportPresenter {

    public interface View {
        void showPhotoImported(int count);
        void showImportError(String message);
        void showPremiumRequired();
    }

    public interface PhotoProvider {
        List<String> readLines(String fileUri);
    }

    private final View view;
    private final PhotoProvider provider;
    private final boolean isPremium;

    public PhotoImportPresenter(View view, PhotoProvider provider, boolean isPremium) {
        this.view = view;
        this.provider = provider;
        this.isPremium = isPremium;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public void importPhotos(String fileUri) {
        if (!isPremium) {
            view.showPremiumRequired();
            return;
        }
        if (fileUri == null || fileUri.isEmpty()) {
            view.showImportError("File URI is empty");
            return;
        }
        List<String> lines = provider.readLines(fileUri);
        if (lines == null || lines.isEmpty()) {
            view.showImportError("No photo lines found");
            return;
        }
        List<String> uniqueLines = new ArrayList<>();
        for (String line : lines) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty() && !uniqueLines.contains(trimmed)) {
                uniqueLines.add(trimmed);
            }
        }
        view.showPhotoImported(uniqueLines.size());
    }
}
