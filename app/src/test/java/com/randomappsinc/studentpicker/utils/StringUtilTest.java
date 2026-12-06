package com.randomappsinc.studentpicker.utils;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Unit tests for {@link StringUtil}.
 *
 * <p>Pure JVM test: StringUtil uses only java.util.Locale and android.text.TextUtils (which
 * is safe on the JVM since it's a null-check helper).
 */
public class StringUtilTest {

    @Test
    public void capitalizeWords_capitalizesFirstLetterOfEachWord() {
        assertEquals("Hello World", StringUtil.capitalizeWords("hello world"));
    }

    @Test
    public void capitalizeWords_preservesRestOfWord() {
        assertEquals("Mcdonald", StringUtil.capitalizeWords("mcdonald"));
    }

    @Test
    public void capitalizeWords_handlesMultipleSpaces() {
        // split("\\s+") collapses multiple spaces into one delimiter
        assertEquals("Hello World", StringUtil.capitalizeWords("hello   world"));
    }

    @Test
    public void capitalizeWords_emptyString_returnsEmpty() {
        assertEquals("", StringUtil.capitalizeWords(""));
    }

    @Test
    public void capitalizeWords_singleWord() {
        assertEquals("Hello", StringUtil.capitalizeWords("hello"));
    }

    @Test
    public void capitalizeWords_leadingAndTrailingSpaces() {
        // split("\\s+") drops leading/trailing empty tokens
        assertEquals("Hello World", StringUtil.capitalizeWords("  hello world  "));
    }
}
