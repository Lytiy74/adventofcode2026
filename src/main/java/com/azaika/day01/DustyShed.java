package com.azaika.day01;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class DustyShed {
    public int solve(int[] input) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < input.length; i++) {
            map.put(input[i], map.getOrDefault(input[i], 0) + 1);
        }
        return map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .mapToInt(e -> e.getKey())
                .reduce(1, (a, b) -> a * b);
    }
}
