package com.fruitwise.model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Full 7-day plan, shopping list, budget analytics, and freshness summary calculated in Java.
 */
public class WeeklyPlan {
    private final String planId;
    private final PlanRequest request;
    private final List<PlannedDay> days = new ArrayList<>();
    private final List<ShoppingListItem> shoppingList = new ArrayList<>();

    private double totalEstimatedCost;
    private double remainingBudget;
    private int budgetUtilizationPercent;
    private int wastePreventionScore;
    private int rainbowVarietyScore;
    private int totalServingsPlanned;
    private int consumeFirstCount;
    private int eatSoonCount;
    private int freshLongerCount;
    private String gardenBuddyTip;

    public WeeklyPlan(String planId, PlanRequest request) {
        this.planId = planId;
        this.request = request;
    }

    public String getPlanId() { return planId; }
    public PlanRequest getRequest() { return request; }
    public List<PlannedDay> getDays() { return days; }
    public List<ShoppingListItem> getShoppingList() { return shoppingList; }

    public void setAnalytics(
            double totalEstimatedCost,
            double remainingBudget,
            int budgetUtilizationPercent,
            int wastePreventionScore,
            int rainbowVarietyScore,
            int totalServingsPlanned,
            int consumeFirstCount,
            int eatSoonCount,
            int freshLongerCount,
            String gardenBuddyTip) {
        this.totalEstimatedCost = totalEstimatedCost;
        this.remainingBudget = remainingBudget;
        this.budgetUtilizationPercent = budgetUtilizationPercent;
        this.wastePreventionScore = wastePreventionScore;
        this.rainbowVarietyScore = rainbowVarietyScore;
        this.totalServingsPlanned = totalServingsPlanned;
        this.consumeFirstCount = consumeFirstCount;
        this.eatSoonCount = eatSoonCount;
        this.freshLongerCount = freshLongerCount;
        this.gardenBuddyTip = gardenBuddyTip;
    }

    public void recalculateCounts() {
        int cf = 0, es = 0, fl = 0;
        for (PlannedDay day : days) {
            for (DailyPick pick : day.getPicks()) {
                switch (pick.getFreshnessClass()) {
                    case "consume-first" -> cf++;
                    case "eat-soon" -> es++;
                    default -> fl++;
                }
            }
        }
        this.consumeFirstCount = cf;
        this.eatSoonCount = es;
        this.freshLongerCount = fl;
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("planId", planId);
        map.put("weeklyBudget", request.getWeeklyBudget());
        map.put("householdSize", request.getHouseholdSize());
        map.put("gardenGoal", request.getGardenGoal());
        map.put("includeVegetables", request.isIncludeVegetables());
        map.put("totalEstimatedCost", totalEstimatedCost);
        map.put("remainingBudget", remainingBudget);
        map.put("budgetUtilizationPercent", budgetUtilizationPercent);
        map.put("wastePreventionScore", wastePreventionScore);
        map.put("rainbowVarietyScore", rainbowVarietyScore);
        map.put("totalServingsPlanned", totalServingsPlanned);
        map.put("consumeFirstCount", consumeFirstCount);
        map.put("eatSoonCount", eatSoonCount);
        map.put("freshLongerCount", freshLongerCount);
        map.put("gardenBuddyTip", gardenBuddyTip);

        int eatenPicks = 0;
        int totalPicks = 0;
        List<Map<String, Object>> dayMaps = new ArrayList<>();
        for (PlannedDay d : days) {
            for (DailyPick p : d.getPicks()) {
                totalPicks++;
                if (p.isEaten()) eatenPicks++;
            }
            dayMaps.add(d.toMap());
        }
        map.put("days", dayMaps);
        map.put("eatenPicksCount", eatenPicks);
        map.put("totalPicksCount", totalPicks);

        int purchasedCount = 0;
        List<Map<String, Object>> shopMaps = new ArrayList<>();
        for (ShoppingListItem item : shoppingList) {
            if (item.isPurchased()) purchasedCount++;
            shopMaps.add(item.toMap());
        }
        map.put("shoppingList", shopMaps);
        map.put("purchasedItemsCount", purchasedCount);
        map.put("totalShoppingItemsCount", shoppingList.size());

        return map;
    }
}
