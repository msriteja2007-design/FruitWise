package com.fruitwise.model;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Tracks real-time progress of a Java backend planning job for the animated loading screen.
 */
public class PlanJobStatus {
    private final String jobId;
    private volatile int stepIndex;
    private volatile int progressPercent;
    private volatile String message;
    private volatile boolean completed;
    private volatile String errorMessage;
    private volatile WeeklyPlan plan;

    public PlanJobStatus(String jobId) {
        this.jobId = jobId;
        this.stepIndex = 0;
        this.progressPercent = 10;
        this.message = "Picking your fresh fruits...";
        this.completed = false;
    }

    public synchronized void update(int stepIndex, int progressPercent, String message) {
        this.stepIndex = stepIndex;
        this.progressPercent = progressPercent;
        this.message = message;
    }

    public synchronized void complete(WeeklyPlan plan) {
        this.stepIndex = 4;
        this.progressPercent = 100;
        this.message = "Your fresh week is ready! 🍓";
        this.plan = plan;
        this.completed = true;
    }

    public synchronized void fail(String errorMessage) {
        this.errorMessage = errorMessage;
        this.completed = true;
    }

    public synchronized Map<String, Object> toMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("jobId", jobId);
        map.put("stepIndex", stepIndex);
        map.put("progressPercent", progressPercent);
        map.put("message", message);
        map.put("completed", completed);
        map.put("errorMessage", errorMessage);
        if (completed && plan != null) {
            map.put("plan", plan.toMap());
        }
        return map;
    }
}
