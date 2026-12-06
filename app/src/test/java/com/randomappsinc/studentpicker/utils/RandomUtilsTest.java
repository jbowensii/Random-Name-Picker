package com.randomappsinc.studentpicker.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

/**
 * Unit tests for {@link RandomUtils}.
 *
 * <p>These tests exercise both shuffle modes without requiring Android framework classes,
 * so they run as pure JVM unit tests.
 */
public class RandomUtilsTest {

    @Test
    public void shuffleSecure_shufflesNonEmptyList() {
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        List<Integer> original = new ArrayList<>(list);
        RandomUtils.shuffleSecure(list);
        assertEquals(original.size(), list.size());
        assertEquals(new java.util.HashSet<>(original), new java.util.HashSet<>(list));
    }

    @Test
    public void shuffleSecure_doesNotCrashOnNull() {
        // Should not throw
        RandomUtils.shuffleSecure(null);
    }

    @Test
    public void shuffleSecure_doesNotCrashOnEmptyList() {
        List<Integer> list = new ArrayList<>();
        RandomUtils.shuffleSecure(list);
        assertTrue(list.isEmpty());
    }

    @Test
    public void shuffleSecure_producesDifferentOrderWithHighProbability() {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 50; i++) {
            list.add(i);
        }
        List<Integer> before = new ArrayList<>(list);
        RandomUtils.shuffleSecure(list);
        boolean changed = false;
        for (int i = 0; i < list.size(); i++) {
            if (!list.get(i).equals(before.get(i))) {
                changed = true;
                break;
            }
        }
        assertTrue("SecureRandom shuffle should reorder a 50-element list", changed);
    }

    @Test
    public void shufflePseudoRandom_shufflesNonEmptyList() {
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        List<Integer> original = new ArrayList<>(list);
        RandomUtils.shufflePseudoRandom(list);
        assertEquals(original.size(), list.size());
        assertEquals(new java.util.HashSet<>(original), new java.util.HashSet<>(list));
    }

    @Test
    public void shufflePseudoRandom_doesNotCrashOnNull() {
        RandomUtils.shufflePseudoRandom(null);
    }

    @Test
    public void shufflePseudoRandom_doesNotCrashOnEmptyList() {
        List<Integer> list = new ArrayList<>();
        RandomUtils.shufflePseudoRandom(list);
        assertTrue(list.isEmpty());
    }

    @Test
    public void shuffleSecure_preservesAllElements() {
        List<String> names = new ArrayList<>(Arrays.asList("Alice", "Bob", "Charlie", "Dana", "Eli"));
        RandomUtils.shuffleSecure(names);
        assertEquals(5, names.size());
        assertTrue(names.contains("Alice"));
        assertTrue(names.contains("Bob"));
        assertTrue(names.contains("Charlie"));
        assertTrue(names.contains("Dana"));
        assertTrue(names.contains("Eli"));
    }
}
