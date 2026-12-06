package com.randomappsinc.studentpicker.premium;

import android.content.Intent;
import android.view.View;

import com.randomappsinc.studentpicker.R;
import com.randomappsinc.studentpicker.init.MyApplication;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = MyApplication.class)
public class BuyPremiumActivityRobolectricTest {

    @Test
    public void onCreate_loadsViews() {
        ActivityController<BuyPremiumActivity> controller =
                Robolectric.buildActivity(BuyPremiumActivity.class);
        BuyPremiumActivity activity = controller.create().start().resume().visible().get();

        assertNotNull(activity);
        View buyButton = activity.findViewById(R.id.buy);
        assertNotNull(buyButton);

        activity.onPremiumPurchaseSuccessful();
        assertEquals(View.GONE, buyButton.getVisibility());

        controller.pause().stop().destroy();
    }
}
