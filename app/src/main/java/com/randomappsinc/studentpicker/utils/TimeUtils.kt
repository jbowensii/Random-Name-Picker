package com.randomappsinc.studentpicker.utils

import java.text.SimpleDateFormat
import java.util.*

/**
 * Utility class for formatting timestamps into human-readable date/time strings.
 * <p>
 * TimeUtils is used by the backup/restore feature to display when a backup was created, using
 * the device's default locale and time zone so the format matches the user's expectations.
 * <p>
 * It is declared as a Kotlin `object` (singleton) because it has no state — only a formatting
 * method that takes a Unix epoch time and returns a formatted string.
 * <p>
 * For a CS graduate:
 *   - Unix epoch time: a Long representing milliseconds since January 1, 1970 00:00:00 UTC.
 *     It is a common way to store timestamps in databases and files because it is an absolute,
 *     unambiguous point in time.
 *   - SimpleDateFormat: Java's class for formatting Date objects into localized strings. The
 *     pattern "EEEE, MMMM d, yyyy - h:mm:ss a" produces output like
 *     "Tuesday, January 5, 2026 - 3:45:12 PM".
 *   - Locale.getDefault() / TimeZone.getDefault(): ensures the formatted string uses the
 *     device's language and time zone rather than forcing a specific one (e.g. a user in Japan
 *     sees Japanese month names and JST).
 *   - object: Kotlin's singleton declaration. Since this class holds no mutable state, a single
 *     shared instance is sufficient.
 */
object TimeUtils {

    // Format pattern: full weekday, full month name, day, year, then time with AM/PM.
    // Example output: "Tuesday, January 5, 2026 - 3:45:12 PM"
    private const val EXACT_TIME_FORMAT = "EEEE, MMMM d, yyyy - h:mm:ss a"

    /**
     * Converts a Unix epoch time (milliseconds) into a human-readable date/time string.
     *
     * @param unixTime the time in milliseconds since the epoch
     * @return a formatted string using the device's default locale and time zone
     */
    fun getLastBackupTime(unixTime: Long): String {
        val date = Date(unixTime)
        val simpleDateFormat = SimpleDateFormat(EXACT_TIME_FORMAT, Locale.getDefault())
        simpleDateFormat.timeZone = TimeZone.getDefault()
        return simpleDateFormat.format(date)
    }
}
