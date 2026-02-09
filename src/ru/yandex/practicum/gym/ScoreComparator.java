package ru.yandex.practicum.gym;

import java.util.Comparator;
import java.util.Map;

public class ScoreComparator implements Comparator<Map.Entry<Coach, Integer>> {
    @Override
    public int compare(Map.Entry<Coach, Integer> e1, Map.Entry<Coach, Integer> e2) {
        return e2.getValue().compareTo(e1.getValue());
    }
}
