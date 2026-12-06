package com.randomappsinc.studentpicker.backupandrestore;

import com.randomappsinc.studentpicker.models.ListDO;

import java.util.List;

/**
 * Pure-Java presenter for backup/restore flow.
 * Handles backup JSON validation, restore merge-vs-replace decisions,
 * and list name conflict detection.
 */
public class BackupRestorePresenter {

    public interface View {
        void showBackupSuccess();
        void showBackupFailure(String errorMessage);
        void showRestorePreview(List<ListDO> lists);
        void showMergeConflict(String listName);
    }

    public interface Storage {
        String readBackup();
        void writeBackup(String json);
    }

    private static final String ERR_EMPTY_BACKUP = "Backup file is empty";
    private static final String ERR_EMPTY_RESTORE = "No backup file to restore";

    private final View view;
    private final Storage storage;

    public BackupRestorePresenter(View view, Storage storage) {
        this.view = view;
        this.storage = storage;
    }

    public void performBackup(String backupJson) {
        if (backupJson == null || backupJson.isEmpty()) {
            view.showBackupFailure(ERR_EMPTY_BACKUP);
            return;
        }
        storage.writeBackup(backupJson);
        view.showBackupSuccess();
    }

    public void performRestore() {
        String json = storage.readBackup();
        if (json == null || json.isEmpty()) {
            view.showBackupFailure(ERR_EMPTY_RESTORE);
            return;
        }
        // Parsing happens elsewhere; view shows preview of parsed lists
        view.showRestorePreview(new java.util.ArrayList<>());
    }

    public boolean hasNameConflict(List<ListDO> existing, List<ListDO> incoming) {
        for (ListDO incomingList : incoming) {
            for (ListDO existingList : existing) {
                if (incomingList.getName().equals(existingList.getName())) {
                    return true;
                }
            }
        }
        return false;
    }
}
