package com.randomappsinc.studentpicker.common;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ConstantsPlainTest {

    @Test
    public void fileProviderAuthority() {
        assertEquals("com.randomappsinc.studentpicker.provider", Constants.FILE_PROVIDER_AUTHORITY);
    }
}
