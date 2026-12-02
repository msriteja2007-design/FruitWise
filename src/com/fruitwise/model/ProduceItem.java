package com.fruitwise.model;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a fruit or vegetable item in the FruitWise produce catalog.
 */
public class ProduceItem {
    public enum FreshnessTier {
        CONSUME_FIRST("Consume First 🍓", "consume-first", 1, 2),
        EAT_SOON("Eat Soon 🍊", "eat-soon", 3, 5),
        FRESH_FOR_LONGER("Fresh for Longer 🍏", "fresh-longer", 6, 14);

        public final String label;
        public final String cssClass;
        public final int minDays;
        public final int maxDays;

        FreshnessTier(String label, String cssClass, int minDays, int maxDays) {
            this.label = label;
            this.cssClass = cssClass;
            this.minDays = minDays;
            this.maxDays = maxDays;
        }
    }

    private final String id;
    private final String name;
    private final String category; // "Fruit" or "Vegetable"
    private final String emoji;
    private final String unitLabel; // e.g., "punnet", "bag", "bunch", "each"
    private final double unitPrice;
    private final int servingsPerUnit;
    private final int shelfLifeDays;
    private final FreshnessTier freshnessTier;
    private final String vitaminHighlight;
    private final String storageTip;
    private final List<String> mealIdeas;
    private final String colorTag;

    public ProduceItem(
            String id,
            String name,
            String category,
            String emoji,
            String unitLabel,
            double unitPrice,
            int servingsPerUnit,
            int shelfLifeDays,
            FreshnessTier freshnessTier,
            String vitaminHighlight,
            String storageTip,
            List<String> mealIdeas,
            String colorTag) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.emoji = emoji;
        this.unitLabel = unitLabel;
        this.unitPrice = unitPrice;
        this.servingsPerUnit = servingsPerUnit;
        this.shelfLifeDays = shelfLifeDays;
        this.freshnessTier = freshnessTier;
        this.vitaminHighlight = vitaminHighlight;
        this.storageTip = storageTip;
        this.mealIdeas = mealIdeas;
        this.colorTag = colorTag;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getEmoji() { return emoji; }
    public String getUnitLabel() { return unitLabel; }
    public double getUnitPrice() { return unitPrice; }
    public int getServingsPerUnit() { return servingsPerUnit; }
    public int getShelfLifeDays() { return shelfLifeDays; }
    public FreshnessTier getFreshnessTier() { return freshnessTier; }
    public String getVitaminHighlight() { return vitaminHighlight; }
    public String getStorageTip() { return storageTip; }
    public List<String> getMealIdeas() { return mealIdeas; }
    public String getColorTag() { return colorTag; }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", id);
        map.put("name", name);
        map.put("category", category);
        map.put("emoji", emoji);
        map.put("unitLabel", unitLabel);
        map.put("unitPrice", unitPrice);
        map.put("servingsPerUnit", servingsPerUnit);
        map.put("shelfLifeDays", shelfLifeDays);
        map.put("freshnessLabel", freshnessTier.label);
        map.put("freshnessClass", freshnessTier.cssClass);
        map.put("vitaminHighlight", vitaminHighlight);
        map.put("storageTip", storageTip);
        map.put("mealIdeas", mealIdeas);
        map.put("colorTag", colorTag);
        return map;
    }
}
