package com.randomappsinc.studentpicker.presentation;

import com.randomappsinc.studentpicker.models.ListInfo;
import com.randomappsinc.studentpicker.models.NameDO;

import java.util.List;

/**
 * Pure-Java presenter for fullscreen presentation mode.
 */
public class PresentationPresenter {

    public interface View {
        void showName(String name, String photoUri);
        void showOutOfNames();
        void speakName(String name);
    }

    private final View view;
    private final ListInfo listInfo;
    private final boolean automaticTts;
    private int currentTextSizeSp;
    private com.randomappsinc.studentpicker.choosing.ChoosingSettings settings;

    public PresentationPresenter(View view, ListInfo listInfo,
                                 com.randomappsinc.studentpicker.choosing.ChoosingSettings settings,
                                 int initialTextSizeSp) {
        this.view = view;
        this.listInfo = listInfo;
        this.settings = settings;
        this.automaticTts = settings.getAutomaticTts();
        this.currentTextSizeSp = initialTextSizeSp > 0 ? initialTextSizeSp : 40;
    }

    public int getCurrentTextSizeSp() {
        return currentTextSizeSp;
    }

    public void setTextSizeSp(int sizeSp) {
        if (sizeSp > 10 && sizeSp < 200) {
            this.currentTextSizeSp = sizeSp;
        }
    }

    public void presentNextName() {
        if (listInfo == null || listInfo.getNumNames() == 0) {
            view.showOutOfNames();
            return;
        }

        List<NameDO> names = listInfo.chooseNames(settings);
        if (names != null && !names.isEmpty()) {
            NameDO chosen = names.get(0);
            view.showName(chosen.getName(), chosen.getPhotoUri());
            if (automaticTts) {
                view.speakName(chosen.getName());
            }
        } else {
            view.showOutOfNames();
        }
    }
}
