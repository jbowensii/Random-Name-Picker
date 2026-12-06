package com.randomappsinc.studentpicker.utils

import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Locale
import java.util.TimeZone

/**
 * Unit tests for {@link TimeUtils}.
 *
 * <p>Pure JVM tests: TimeUtils uses java.util.Date and java.text.SimpleDateFormat,
 * both available on the JVM. Tests control the time zone and locale deterministically.
 */
class TimeUtilsTest {

    @Test
    fun getLastBackupTime_formatsTimestamp() {
        // Set deterministic locale and timezone
        val savedLocale = Locale.getDefault()
        val savedTimeZone = TimeZone.getDefault()
        try {
            Locale.setDefault(Locale.US)
            TimeZone.setDefault(TimeZone.getTimeZone("UTC"))
            // Midnight UTC — timezone-independent hour
            val unixTime = 1767225600000L // 2026-01-01 00:00:00 UTC
            val result = TimeUtils.getLastBackupTime(unixTime)
            assertEquals("Thursday, January 1, 2026 - 12:00:00 AM", result)
        } finally {
            Locale.setDefault(savedLocale)
            TimeZone.setDefault(savedTimeZone)
        }
    }

    @Test
    fun getLastBackupTime_zeroEpoch_returns1970Date() {
        val savedLocale = Locale.getDefault()
        val savedTimeZone = TimeZone.getDefault()
        try {
            Locale.setDefault(Locale.US)
            TimeZone.setDefault(TimeZone.getTimeZone("UTC"))
            val result = TimeUtils.getLastBackupTime(0L)
            assertEquals("Thursday, January 1, 1970 - 12:00:00 AM", result)
        } finally {
            Locale.setDefault(savedLocale)
            TimeZone.setDefault(savedTimeZone)
        }
    }
}
