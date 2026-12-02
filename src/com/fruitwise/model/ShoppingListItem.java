package com.fruitwise.model;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Aggregated grocery item in the shopping list computed by Java.
 */
public class ShoppingListItem {
    private final String produceId;
    private final String name;
    private final String category;
    private final String emoji;
    private final String unitLabel;
    private int unitsToBuy;
    private final double unitPrice;
    private double lineTotal;
    private final String freshnessLabel;
    private final String freshnessClass;
    private final String storageTip;
    private final boolean alreadyInPantry;
    private boolean purchased;

    public ShoppingListItem(ProduceItem item, int unitsToBuy, boolean alreadyInPantry) {
        this.produceId = item.getId();
        this.name = item.getName();
        this.category = item.getCategory();
        this.emoji = item.getEmoji();
        this.unitLabel = item.getUnitLabel();
        this.unitsToBuy = unitsToBuy;
        this.unitPrice = item.getUnitPrice();
        this.alreadyInPantry = alreadyInPantry;
        this.lineTotal = alreadyInPantry ? 0.0 : Math.round(unitsToBuy * item.getUnitPrice() * 100.0) / 100.0;
        this.freshnessLabel = item.getFreshnessTier().label;
        this.freshnessClass = item.getFreshnessTier().cssClass;
        this.storageTip = item.getStorageTip();
        this.purchased = alreadyInPantry;
    }

    public String getProduceId() { return produceId; }
    public String getName() { return name; }
    public int getUnitsToBuy() { return unitsToBuy; }
    public double getLineTotal() { return lineTotal; }
    public boolean isAlreadyInPantry() { return alreadyInPantry; }
    public boolean isPurchased() { return purchased; }
    public void setPurchased(boolean purchased) { this.purchased = purchased; }
    public String getFreshnessClass() { return freshnessClass; }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("produceId", produceId);
        map.put("name", name);
        map.put("category", category);
        map.put("emoji", emoji);
        map.put("unitLabel", unitLabel);
        map.put("unitsToBuy", unitsToBuy);
        map.put("unitPrice", unitPrice);
        map.put("lineTotal", lineTotal);
        map.put("freshnessLabel", freshnessLabel);
        map.put("freshnessClass", freshnessClass);
        map.put("storageTip", storageTip);
        map.put("alreadyInPantry", alreadyInPantry);
        map.put("purchased", purchased);
        return map;
    }
}
