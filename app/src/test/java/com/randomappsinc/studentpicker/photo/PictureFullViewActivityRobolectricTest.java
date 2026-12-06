package com.randomappsinc.studentpicker.photo;

import android.content.Intent;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;

import com.randomappsinc.studentpicker.R;
import com.randomappsinc.studentpicker.init.MyApplication;
import com.squareup.picasso.Picasso;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;
import org.robolectric.shadows.ShadowLooper;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class PictureFullViewActivityRobolectricTest {

    @Before
    public void setUp() {
        try {
            Picasso.setSingletonInstance(new Picasso.Builder(RuntimeEnvironment.application).build());
        } catch (IllegalStateException ignored) {
            // Already set
        }
    }

    @Test
    public void onCreate_withCaption_displaysCaption() {
        Intent intent = new Intent(RuntimeEnvironment.application, PictureFullViewActivity.class);
        intent.putExtra(PictureFullViewActivity.IMAGE_URL_KEY, "file:///fake/path.jpg");
        intent.putExtra(PictureFullViewActivity.CAPTION_KEY, "Sample Caption");

        ActivityController<PictureFullViewActivity> controller =
                Robolectric.buildActivity(PictureFullViewActivity.class, intent);
        PictureFullViewActivity activity = controller.create().start().resume().visible().get();

        assertNotNull(activity);
        TextView caption = activity.findViewById(R.id.picture_caption);
        assertEquals("Sample Caption", caption.getText().toString());
        assertEquals(View.VISIBLE, caption.getVisibility());

        controller.pause().stop().destroy();
    }

    @Test
    public void onCreate_withoutCaption_hidesCaption() {
        Intent intent = new Intent(RuntimeEnvironment.application, PictureFullViewActivity.class);
        intent.putExtra(PictureFullViewActivity.IMAGE_URL_KEY, "file:///fake/path.jpg");

        ActivityController<PictureFullViewActivity> controller =
                Robolectric.buildActivity(PictureFullViewActivity.class, intent);
        PictureFullViewActivity activity = controller.create().start().resume().visible().get();

        assertNotNull(activity);
        TextView caption = activity.findViewById(R.id.picture_caption);
        assertEquals(View.GONE, caption.getVisibility());

        ShadowLooper.idleMainLooper();

        controller.pause().stop().destroy();
    }
}
