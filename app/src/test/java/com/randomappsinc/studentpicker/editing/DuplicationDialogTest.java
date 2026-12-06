package com.randomappsinc.studentpicker.editing;

import org.junit.Test;

import static org.junit.Assert.assertNotNull;

/**
 * Unit tests for {@link DuplicationDialog}.
 */
public class DuplicationDialogTest {

    @Test
    public void classExists() {
        assertNotNull(DuplicationDialog.class);
    }

    @Test
    public void parseAmountSafely_methodExists() throws Exception {
        assertNotNull(DuplicationDialog.class.getDeclaredMethod(
            "parseAmountSafely", String.class));
    }
}
