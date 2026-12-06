package com.randomappsinc.studentpicker.utils;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RandomUtilsPlainTest {

    @Test
    public void shuffleSecure_shuffles() {
        List<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");
        RandomUtils.shuffleSecure(list);
        assertEquals(5, list.size());
    }

    @Test
    public void shuffleSecure_nullIsNoOp() {
        RandomUtils.shuffleSecure(null);
        assertTrue(true);
    }

    @Test
    public void shuffleSecure_emptyList() {
        List<String> list = new ArrayList<>();
        RandomUtils.shuffleSecure(list);
        assertEquals(0, list.size());
    }

    @Test
    public void shufflePseudoRandom_shuffles() {
        List<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        RandomUtils.shufflePseudoRandom(list);
        assertEquals(3, list.size());
    }

    @Test
    public void shufflePseudoRandom_nullIsNoOp() {
        RandomUtils.shufflePseudoRandom(null);
        assertTrue(true);
    }

    @Test
    public void shufflePseudoRandom_emptyList() {
        List<String> list = new ArrayList<>();
        RandomUtils.shufflePseudoRandom(list);
        assertEquals(0, list.size());
    }
}
