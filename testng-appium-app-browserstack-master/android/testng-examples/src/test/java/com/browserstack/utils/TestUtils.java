package com.browserstack.utils;

import java.util.HashMap;
import java.util.Map;

public class TestUtils {

    public static int extractIndex(String desc) {
        String[] parts = desc.split(" ");
        String ordinal = parts[0].toLowerCase();

        Map<String, Integer> ordinalMap = new HashMap<>();
        ordinalMap.put("1st", 1);
        ordinalMap.put("2nd", 2);
        ordinalMap.put("3rd", 3);
        ordinalMap.put("4th", 4);
        ordinalMap.put("5th", 5);
        ordinalMap.put("6th", 6);
        ordinalMap.put("7th", 7);
        ordinalMap.put("8th", 8);
        ordinalMap.put("9th", 9);

        return ordinalMap.getOrDefault(ordinal, 1);
    }
}
