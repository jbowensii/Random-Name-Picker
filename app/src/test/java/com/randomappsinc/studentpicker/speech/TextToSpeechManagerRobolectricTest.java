package com.randomappsinc.studentpicker.speech;

import android.content.Context;
import android.speech.tts.TextToSpeech;

import com.randomappsinc.studentpicker.common.Language;
import com.randomappsinc.studentpicker.init.MyApplication;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class TextToSpeechManagerRobolectricTest {

    private TextToSpeechManager ttsManager;
    private boolean failureReported;

    @Before
    public void setUp() {
        Context context = RuntimeEnvironment.application;
        failureReported = false;
        ttsManager = new TextToSpeechManager(context, () -> failureReported = true);
    }

    @Test
    public void onInit_failure_reportsFailureOnSpeak() {
        ttsManager.onInit(TextToSpeech.ERROR);
        ttsManager.speak("Hello", Language.ENGLISH);
        assertTrue(failureReported);
    }

    @Test
    public void onInit_success_speaksAllLanguagesWithoutCrash() {
        ttsManager.onInit(TextToSpeech.SUCCESS);

        int[] languages = new int[]{
                Language.DEFAULT, Language.ENGLISH, Language.SPANISH, Language.FRENCH,
                Language.JAPANESE, Language.PORTUGUESE, Language.CHINESE, Language.GERMAN,
                Language.ITALIAN, Language.KOREAN, Language.HINDI, Language.BENGALI,
                Language.RUSSIAN, Language.NORWEGIAN
        };

        for (int lang : languages) {
            ttsManager.speak("Test " + lang, lang);
        }
    }
}
