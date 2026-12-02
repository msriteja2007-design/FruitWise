package com.fruitwise.model;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A single scheduled fruit or vegetable pick on a specific day of the week.
 */
public class DailyPick {
    private String pickId;
    private String produceId;
    private String name;
    private String category;
    private String emoji;
    private String freshnessLabel;
    private String freshnessClass;
    private String mealIdea;
    private int servings;
    private boolean fromPantry;
    private boolean eaten;

    public DailyPick(
            String pickId,
            ProduceItem item,
            String mealIdea,
            int servings,
            boolean fromPantry) {
        this.pickId = pickId;
        this.produceId = item.getId();
        this.name = item.getName();
        this.category = item.getCategory();
        this.emoji = item.getEmoji();
        this.freshnessLabel = item.getFreshnessTier().label;
        this.freshnessClass = item.getFreshnessTier().cssClass;
        this.mealIdea = mealIdea;
        this.servings = servings;
        this.fromPantry = fromPantry;
        this.eaten = false;
    }

    public String getPickId() { return pickId; }
    public String getProduceId() { return produceId; }
    public String getName() { return name; }
    public String getFreshnessClass() { return freshnessClass; }
    public boolean isEaten() { return eaten; }
    public void setEaten(boolean eaten) { this.eaten = eaten; }

    public void replaceWith(ProduceItem item, String newMealIdea) {
        this.produceId = item.getId();
        this.name = item.getName();
        this.category = item.getCategory();
        this.emoji = item.getEmoji();
        this.freshnessLabel = item.getFreshnessTier().label;
        this.freshnessClass = item.getFreshnessTier().cssClass;
        this.mealIdea = newMealIdea;
        this.eaten = false;
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("pickId", pickId);
        map.put("produceId", produceId);
        map.put("name", name);
        map.put("category", category);
        map.put("emoji", emoji);
        map.put("freshnessLabel", freshnessLabel);
        map.put("freshnessClass", freshnessClass);
        map.put("mealIdea", mealIdea);
        map.put("servings", servings);
        map.put("fromPantry", fromPantry);
        map.put("eaten", eaten);
        return map;
    }
}
