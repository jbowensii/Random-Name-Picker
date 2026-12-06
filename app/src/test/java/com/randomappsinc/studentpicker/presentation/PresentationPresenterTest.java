package com.randomappsinc.studentpicker.presentation;

import com.randomappsinc.studentpicker.models.ListInfo;
import com.randomappsinc.studentpicker.models.NameDO;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class PresentationPresenterTest {

    private static class FakeView implements PresentationPresenter.View {
        String lastName = null;
        String lastPhoto = null;
        boolean outOfNamesShown = false;
        String lastSpoken = null;

        @Override
        public void showName(String name, String photoUri) {
            this.lastName = name;
            this.lastPhoto = photoUri;
        }

        @Override
        public void showOutOfNames() {
            this.outOfNamesShown = true;
        }

        @Override
        public void speakName(String name) {
            this.lastSpoken = name;
        }
    }

    private FakeView view;
    private ListInfo listInfo;

    private ListInfo makeList(String... names) {
        Map<String, NameDO> map = new HashMap<>();
        List<String> unique = new ArrayList<>();
        int count = 0;
        for (int i = 0; i < names.length; i++) {
            String n = names[i];
            map.put(n, new NameDO(i + 1, n, 1, "photo://" + n));
            unique.add(n);
            count++;
        }
        return new ListInfo(map, unique, count, new ArrayList<NameDO>());
    }

    @Before
    public void setUp() {
        view = new FakeView();
        listInfo = makeList("Alice", "Bob");
    }

    @Test
    public void presentNextName_displaysNameAndSpeaks() {
        com.randomappsinc.studentpicker.choosing.ChoosingSettings settings =
                new com.randomappsinc.studentpicker.choosing.ChoosingSettings();
        settings.setAutomaticTts(true);
        PresentationPresenter presenter =
                new PresentationPresenter(view, listInfo, settings, 48);
        presenter.presentNextName();

        assertNotNull(view.lastName);
        assertEquals(view.lastName, view.lastSpoken);
        assertEquals(48, presenter.getCurrentTextSizeSp());
    }

    @Test
    public void presentNextName_noAutoTts_doesNotSpeak() {
        com.randomappsinc.studentpicker.choosing.ChoosingSettings settings =
                new com.randomappsinc.studentpicker.choosing.ChoosingSettings();
        PresentationPresenter presenter =
                new PresentationPresenter(view, listInfo, settings, 48);
        presenter.presentNextName();

        assertNotNull(view.lastName);
        assertEquals(null, view.lastSpoken);
    }

    @Test
    public void presentNextName_emptyList_showsOutOfNames() {
        ListInfo empty = makeList();
        com.randomappsinc.studentpicker.choosing.ChoosingSettings settings =
                new com.randomappsinc.studentpicker.choosing.ChoosingSettings();
        PresentationPresenter presenter =
                new PresentationPresenter(view, empty, settings, 40);
        presenter.presentNextName();

        assertTrue(view.outOfNamesShown);
    }

    @Test
    public void setTextSize_withinBounds_updates() {
        com.randomappsinc.studentpicker.choosing.ChoosingSettings settings =
                new com.randomappsinc.studentpicker.choosing.ChoosingSettings();
        PresentationPresenter presenter =
                new PresentationPresenter(view, listInfo, settings, 40);
        presenter.setTextSizeSp(60);
        assertEquals(60, presenter.getCurrentTextSizeSp());

        // Out of bounds -> ignored
        presenter.setTextSizeSp(5);
        assertEquals(60, presenter.getCurrentTextSizeSp());
    }
}
