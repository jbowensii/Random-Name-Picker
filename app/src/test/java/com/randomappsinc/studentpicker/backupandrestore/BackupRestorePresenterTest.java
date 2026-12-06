package com.randomappsinc.studentpicker.backupandrestore;

import com.randomappsinc.studentpicker.models.ListDO;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class BackupRestorePresenterTest {

    private static class FakeStorage implements BackupRestorePresenter.Storage {
        String stored = null;

        @Override
        public String readBackup() {
            return stored;
        }

        @Override
        public void writeBackup(String json) {
            stored = json;
        }
    }

    private static class FakeView implements BackupRestorePresenter.View {
        boolean successShown = false;
        String lastFailure = null;
        List<ListDO> lastPreview = null;
        String lastConflictName = null;

        @Override
        public void showBackupSuccess() {
            successShown = true;
        }

        @Override
        public void showBackupFailure(String errorMessage) {
            lastFailure = errorMessage;
        }

        @Override
        public void showRestorePreview(List<ListDO> lists) {
            lastPreview = new ArrayList<>(lists);
        }

        @Override
        public void showMergeConflict(String listName) {
            lastConflictName = listName;
        }
    }

    private BackupRestorePresenter presenter;
    private FakeStorage storage;
    private FakeView view;

    @Before
    public void setUp() {
        storage = new FakeStorage();
        view = new FakeView();
        presenter = new BackupRestorePresenter(view, storage);
    }

    @Test
    public void performBackup_withJson_succeeds() {
        presenter.performBackup("{\"lists\":[]}");
        assertTrue(view.successShown);
        assertEquals("{\"lists\":[]}", storage.stored);
    }

    @Test
    public void performBackup_empty_showsFailure() {
        presenter.performBackup("");
        presenter.performBackup(null);
        assertFalse(view.successShown);
    }

    @Test
    public void performRestore_withoutBackup_showsFailure() {
        presenter.performRestore();
        assertEquals(null, view.lastPreview);
    }

    @Test
    public void hasNameConflict_whenMatch_returnsTrue() {
        List<ListDO> existing = new ArrayList<>();
        existing.add(new ListDO(1, "My List"));
        List<ListDO> incoming = new ArrayList<>();
        incoming.add(new ListDO(2, "My List"));
        assertTrue(presenter.hasNameConflict(existing, incoming));
    }

    @Test
    public void hasNameConflict_noMatch_returnsFalse() {
        List<ListDO> existing = new ArrayList<>();
        existing.add(new ListDO(1, "List A"));
        List<ListDO> incoming = new ArrayList<>();
        incoming.add(new ListDO(2, "List B"));
        assertFalse(presenter.hasNameConflict(existing, incoming));
    }
}
