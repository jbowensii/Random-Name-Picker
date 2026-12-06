package com.randomappsinc.studentpicker.utils;

import com.randomappsinc.studentpicker.choosing.ChoosingSettings;
import com.randomappsinc.studentpicker.models.NameDO;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class NameUtilsPlainTest {

    @Test
    public void getPrefix_zero() {
        assertEquals("1. ", NameUtils.getPrefix(0));
    }

    @Test
    public void getPrefix_five() {
        assertEquals("6. ", NameUtils.getPrefix(5));
    }

    @Test
    public void flattenListToString_showAsListTrue() {
        List<String> names = new ArrayList<>();
        names.add("Alice");
        names.add("Bob");
        ChoosingSettings settings = new ChoosingSettings();
        settings.setShowAsList(true);
        String result = NameUtils.flattenListToString(names, settings);
        assertEquals("1. Alice\n2. Bob", result);
    }

    @Test
    public void flattenListToString_showAsListFalse() {
        List<String> names = new ArrayList<>();
        names.add("Alice");
        names.add("Bob");
        ChoosingSettings settings = new ChoosingSettings();
        settings.setShowAsList(false);
        String result = NameUtils.flattenListToString(names, settings);
        assertEquals("Alice\nBob", result);
    }

    @Test
    public void convertNameListToString_showAsListTrue() {
        List<NameDO> names = new ArrayList<>();
        names.add(new NameDO(1, "Alice", 1, null));
        names.add(new NameDO(2, "Bob", 1, null));
        ChoosingSettings settings = new ChoosingSettings();
        settings.setShowAsList(true);
        String result = NameUtils.convertNameListToString(names, settings);
        assertEquals("1. Alice\n2. Bob", result);
    }

    @Test
    public void convertNameListToString_showAsListFalse() {
        List<NameDO> names = new ArrayList<>();
        names.add(new NameDO(1, "Alice", 1, null));
        names.add(new NameDO(2, "Bob", 1, null));
        ChoosingSettings settings = new ChoosingSettings();
        settings.setShowAsList(false);
        String result = NameUtils.convertNameListToString(names, settings);
        assertEquals("Alice\nBob", result);
    }

    @Test
    public void getDisplayTextForName_amountOne() {
        NameDO name = new NameDO(1, "Alice", 1, null);
        assertEquals("Alice", NameUtils.getDisplayTextForName(name));
    }

    @Test
    public void getDisplayTextForName_amountMoreThanOne() {
        NameDO name = new NameDO(1, "Alice", 3, null);
        assertEquals("Alice (3)", NameUtils.getDisplayTextForName(name));
    }
}
