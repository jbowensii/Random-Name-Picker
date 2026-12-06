package com.randomappsinc.studentpicker.common;

import androidx.annotation.IntDef;

/**
 * Custom annotation that marks an int parameter, field, or return value as a language code.
 * <p>
 * This is a type-safe enum replacement: instead of passing raw ints to methods that expect a
 * language, we annotate them with @Language. Static analysis tools (and Android Studio) can
 * then flag calls that pass an invalid int (e.g. 99) instead of one of the defined constants.
 * <p>
 * For a CS graduate:
 *   - @IntDef: an AndroidX annotation that tells the compiler and static-analysis tools that an
 *     int-typed element should only take one of a fixed set of constant values. It's like a
 *     lightweight enum enforced at compile time by lint tools, not at runtime by the JVM.
 *   - The annotation lists all valid constants (DEFAULT, ENGLISH, SPANISH, ...). Any other int
 *     value would be flagged by lint as a potential bug.
 *   - DEFAULT = -1 is a sentinel meaning "no language selected / use system default."
 *   - This pattern avoids the overhead of a full Java enum (which creates a class and instances)
 *     while still giving compile-time safety.
 */
@IntDef({
        Language.DEFAULT,
        Language.ENGLISH,
        Language.SPANISH,
        Language.FRENCH,
        Language.JAPANESE,
        Language.PORTUGUESE,
        Language.CHINESE,
        Language.GERMAN,
        Language.ITALIAN,
        Language.KOREAN,
        Language.HINDI,
        Language.BENGALI,
        Language.RUSSIAN,
        Language.NORWEGIAN
})
public @interface Language {
    int DEFAULT = -1;
    int ENGLISH = 0;
    int SPANISH = 1;
    int FRENCH = 2;
    int JAPANESE = 3;
    int PORTUGUESE = 4;
    int CHINESE = 5;
    int GERMAN = 6;
    int ITALIAN = 7;
    int KOREAN = 8;
    int HINDI = 9;
    int BENGALI = 10;
    int RUSSIAN = 11;
    int NORWEGIAN = 12;
}
