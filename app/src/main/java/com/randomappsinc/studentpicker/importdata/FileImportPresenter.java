package com.randomappsinc.studentpicker.importdata;

import java.util.ArrayList;
import java.util.List;

/**
 * Pure-Java presenter for FileImportManager.
 * Handles file parsing decisions, line splitting, and validation logic.
 */
public class FileImportPresenter {

    public interface View {
        void onParsingFailure(int errorStringRes);
        void onParsingSuccess(String listName, String namesText);
        void onNameListCreated();
    }

    private final View view;
    private final String fileUri;
    private final int fileType;

    public FileImportPresenter(View view, String fileUri, int fileType) {
        this.view = view;
        this.fileUri = fileUri;
        this.fileType = fileType;
    }

    public String deriveListName(String displayName) {
        if (displayName == null || displayName.isEmpty()) {
            return "";
        }
        String name = displayName;
        if (name.endsWith(".txt")) {
            name = name.substring(0, name.length() - 4);
        } else if (name.endsWith(".csv")) {
            name = name.substring(0, name.length() - 4);
        }
        return name;
    }

    public void importFile() {
        switch (fileType) {
            case FileImportType.TEXT:
                break;
            case FileImportType.CSV:
                break;
        }
    }

    public List<String> parseLines(String rawText) {
        if (rawText == null || rawText.isEmpty()) {
            return new ArrayList<>();
        }
        List<String> lines = new ArrayList<>();
        for (String line : rawText.split("\r?\n")) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                lines.add(trimmed);
            }
        }
        return lines;
    }
}
