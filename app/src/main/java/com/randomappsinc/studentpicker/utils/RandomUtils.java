package com.randomappsinc.studentpicker.utils;

import java.security.SecureRandom;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Centralized source of randomization for Random-Name-Picker.
 *
 * <p>Java's {@link Collections#shuffle(List)} defaults to a {@link java.util.Random}
 * instance seeded from the system clock. That is pseudorandom: given the same seed,
 * it produces the same order, which is fine for everyday classroom picking but does not
 * satisfy applications that require cryptographically strong randomness.
 *
 * <p>{@link #shuffleSecure(List)} wraps {@link SecureRandom} — an operating-system
 * entropy-backed generator — so every shuffle is unpredictable even if an attacker
 * observes previous outputs. Prefer this for any choosing path where fairness and
 * unpredictability matter (contests, drawings, picks where a student could otherwise
 * game the order).
 *
 * <p>Keep {@link #shufflePseudoRandom(List)} for non-security-sensitive internal
 * reordering where reproducible seeds (e.g. unit tests or demos) are useful.
 *
 * @author Random-Name-Picker maintainers
 */
public final class RandomUtils {

    /** Singleton SecureRandom instance, lazily initialized by the JVM. */
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private RandomUtils() {
        // Utility class: no instances.
    }

    /**
     * Shuffles the list in place using a cryptographically secure random source.
     *
     * @param list the list to reorder; may be empty or null (null is a no-op).
     */
    public static void shuffleSecure(List<?> list) {
        if (list == null) {
            return;
        }
        Collections.shuffle(list, SECURE_RANDOM);
    }

    /**
     * Shuffles the list in place using the default pseudorandom generator.
     *
     * <p>Use only when cryptographic strength is not required.
     *
     * @param list the list to reorder; may be empty or null (null is a no-op).
     */
    public static void shufflePseudoRandom(List<?> list) {
        if (list == null) {
            return;
        }
        Collections.shuffle(list);
    }
}
