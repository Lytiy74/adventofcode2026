package com.azaika.day01;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Gatherers;

public class DustyShed {

    public int solve(int[] input) {
        return Arrays.stream(input)
                .boxed()
                .gather(Gatherers.fold(
                        HashMap<Integer, Integer>::new,
                        (map, element) -> {
                            map.merge(element, 1, Integer::sum);
                            return map;
                        }))
                .flatMap(map -> map.entrySet().stream())
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .mapToInt(Map.Entry::getKey)
                .reduce(1, Math::multiplyExact);
    }
}
