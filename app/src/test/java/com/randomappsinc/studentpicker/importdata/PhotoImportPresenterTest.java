package com.randomappsinc.studentpicker.importdata;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PhotoImportPresenterTest {

    private static class FakeProvider implements PhotoImportPresenter.PhotoProvider {
        List<String> lines = new ArrayList<>();
        boolean readCalled = false;

        @Override
        public List<String> readLines(String fileUri) {
            readCalled = true;
            return new ArrayList<>(lines);
        }
    }

    private static class FakeView implements PhotoImportPresenter.View {
        int importedCount = -1;
        String lastError = null;
        boolean premiumRequired = false;

        @Override
        public void showPhotoImported(int count) {
            importedCount = count;
        }

        @Override
        public void showImportError(String message) {
            lastError = message;
        }

        @Override
        public void showPremiumRequired() {
            premiumRequired = true;
        }
    }

    @Test
    public void freeUser_import_showsPremium() {
        FakeProvider provider = new FakeProvider();
        FakeView view = new FakeView();
        PhotoImportPresenter p = new PhotoImportPresenter(view, provider, false);
        p.importPhotos("file:///test.txt");

        assertTrue(view.premiumRequired);
        assertEquals(null, view.lastError);
        assertEquals(-1, view.importedCount);
        assertFalse(provider.readCalled);
    }

    @Test
    public void import_emptyUri_showsError() {
        FakeProvider provider = new FakeProvider();
        FakeView view = new FakeView();
        PhotoImportPresenter p = new PhotoImportPresenter(view, provider, true);
        p.importPhotos("");

        assertEquals("File URI is empty", view.lastError);
    }

    @Test
    public void import_withLines_countsUnique() {
        FakeProvider provider = new FakeProvider();
        provider.lines.add("Alice");
        provider.lines.add("  Bob  ");
        provider.lines.add("Alice");
        provider.lines.add("   ");
        provider.lines.add("Charlie");

        FakeView view = new FakeView();
        PhotoImportPresenter p = new PhotoImportPresenter(view, provider, true);
        p.importPhotos("file:///test.txt");

        assertEquals(3, view.importedCount);
        assertTrue(provider.readCalled);
    }

    @Test
    public void import_emptyLines_showsError() {
        FakeProvider provider = new FakeProvider();
        FakeView view = new FakeView();
        PhotoImportPresenter p = new PhotoImportPresenter(view, provider, true);
        p.importPhotos("file:///empty.txt");

        assertEquals("No photo lines found", view.lastError);
    }
}
