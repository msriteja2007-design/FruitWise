package com.fruitwise.model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * One of the 7 pastel day cards in the FruitWise weekly garden planner.
 */
public class PlannedDay {
    private final int dayIndex; // 1..7
    private final String dayName;
    private final String themeTitle;
    private final String pastelTint;
    private final List<DailyPick> picks = new ArrayList<>();

    public PlannedDay(int dayIndex, String dayName, String themeTitle, String pastelTint) {
        this.dayIndex = dayIndex;
        this.dayName = dayName;
        this.themeTitle = themeTitle;
        this.pastelTint = pastelTint;
    }

    public int getDayIndex() { return dayIndex; }
    public String getDayName() { return dayName; }
    public List<DailyPick> getPicks() { return picks; }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("dayIndex", dayIndex);
        map.put("dayName", dayName);
        map.put("themeTitle", themeTitle);
        map.put("pastelTint", pastelTint);
        List<Map<String, Object>> pickMaps = new ArrayList<>();
        int eatenCount = 0;
        for (DailyPick p : picks) {
            if (p.isEaten()) eatenCount++;
            pickMaps.add(p.toMap());
        }
        map.put("picks", pickMaps);
        map.put("eatenCount", eatenCount);
        map.put("totalCount", picks.size());
        return map;
    }
}
