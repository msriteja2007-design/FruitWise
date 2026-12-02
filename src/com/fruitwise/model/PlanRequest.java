package com.fruitwise.model;

import java.util.ArrayList;
import java.util.List;

/**
 * User configuration sent to the Java planning engine.
 */
public class PlanRequest {
    private double weeklyBudget = 42.0;
    private int householdSize = 2;
    private String gardenGoal = "zero-waste"; // zero-waste, balanced, vitamin-boost, budget-harvest
    private boolean includeVegetables = true;
    private List<String> favoriteIds = new ArrayList<>();
    private List<String> pantryIds = new ArrayList<>();

    public double getWeeklyBudget() { return weeklyBudget; }
    public void setWeeklyBudget(double weeklyBudget) {
        this.weeklyBudget = Math.max(10.0, Math.min(250.0, weeklyBudget));
    }

    public int getHouseholdSize() { return householdSize; }
    public void setHouseholdSize(int householdSize) {
        this.householdSize = Math.max(1, Math.min(8, householdSize));
    }

    public String getGardenGoal() { return gardenGoal; }
    public void setGardenGoal(String gardenGoal) {
        if (gardenGoal != null && !gardenGoal.isBlank()) {
            this.gardenGoal = gardenGoal;
        }
    }

    public boolean isIncludeVegetables() { return includeVegetables; }
    public void setIncludeVegetables(boolean includeVegetables) {
        this.includeVegetables = includeVegetables;
    }

    public List<String> getFavoriteIds() { return favoriteIds; }
    public void setFavoriteIds(List<String> favoriteIds) {
        this.favoriteIds = favoriteIds != null ? favoriteIds : new ArrayList<>();
    }

    public List<String> getPantryIds() { return pantryIds; }
    public void setPantryIds(List<String> pantryIds) {
        this.pantryIds = pantryIds != null ? pantryIds : new ArrayList<>();
    }
}
