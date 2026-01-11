package com.example.demo;

public class Battery {
    private String type;
    private int energyDensity; // Wh/kg
    private int cycleLife; // cycles
    private double costPerKwh; // $
    private int safetyScore; // 1-10

    public Battery(String type, int energyDensity, int cycleLife, double costPerKwh, int safetyScore) {
        this.type = type;
        this.energyDensity = energyDensity;
        this.cycleLife = cycleLife;
        this.costPerKwh = costPerKwh;
        this.safetyScore = safetyScore;
    }

    // Getters
    public String getType() {
        return type;
    }

    public int getEnergyDensity() {
        return energyDensity;
    }

    public int getCycleLife() {
        return cycleLife;
    }

    public double getCostPerKwh() {
        return costPerKwh;
    }

    public int getSafetyScore() {
        return safetyScore;
    }

    // Setters
    public void setType(String type) {
        this.type = type;
    }

    public void setEnergyDensity(int energyDensity) {
        this.energyDensity = energyDensity;
    }

    public void setCycleLife(int cycleLife) {
        this.cycleLife = cycleLife;
    }

    public void setCostPerKwh(double costPerKwh) {
        this.costPerKwh = costPerKwh;
    }

    public void setSafetyScore(int safetyScore) {
        this.safetyScore = safetyScore;
    }
}