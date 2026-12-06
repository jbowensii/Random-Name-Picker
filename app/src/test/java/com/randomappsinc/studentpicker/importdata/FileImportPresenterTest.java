package com.randomappsinc.studentpicker.importdata;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class FileImportPresenterTest {

    private static class FakeView implements FileImportPresenter.View {
        int lastError = -1;
        String lastListName = null;
        String lastNamesText = null;
        boolean listCreated = false;

        @Override
        public void onParsingFailure(int errorStringRes) {
            lastError = errorStringRes;
        }

        @Override
        public void onParsingSuccess(String listName, String namesText) {
            lastListName = listName;
            lastNamesText = namesText;
        }

        @Override
        public void onNameListCreated() {
            listCreated = true;
        }
    }

    private FileImportPresenter presenter;
    private FakeView view;

    @Before
    public void setUp() {
        view = new FakeView();
        presenter = new FileImportPresenter(view, "file:///test.txt", FileImportType.TEXT);
    }

    @Test
    public void deriveListName_stripsTxtExtension() {
        assertEquals("my_list", presenter.deriveListName("my_list.txt"));
    }

    @Test
    public void deriveListName_stripsCsvExtension() {
        assertEquals("names", presenter.deriveListName("names.csv"));
    }

    @Test
    public void deriveListName_emptyReturnsEmpty() {
        assertEquals("", presenter.deriveListName(""));
        assertEquals("", presenter.deriveListName(null));
    }

    @Test
    public void deriveListName_noExtension_unchanged() {
        assertEquals("hello", presenter.deriveListName("hello"));
    }

    @Test
    public void parseLines_splitsAndTrims() {
        List<String> lines = presenter.parseLines("Alice\n  Bob  \n\nCharlie\n");
        assertEquals(3, lines.size());
        assertEquals("Alice", lines.get(0));
        assertEquals("Bob", lines.get(1));
        assertEquals("Charlie", lines.get(2));
    }

    @Test
    public void parseLines_emptyReturnsEmpty() {
        assertTrue(presenter.parseLines("").isEmpty());
        assertTrue(presenter.parseLines(null).isEmpty());
    }

    @Test
    public void importFile_textType_doesNotCrash() {
        presenter.importFile();
    }
}
