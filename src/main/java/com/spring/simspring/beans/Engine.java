package com.spring.simspring.beans;

public class Engine {
    private String engineName;
    private String fuelType;
    private String hp;

    public Engine() {

    }

    public Engine(String engineName, String fuelType,String hp) {
        this.engineName = engineName;
        this.fuelType = fuelType;
        this.hp = hp;
    }

    public String getEngineName() {
        return engineName;
    }

    public void setEngineName(String engineName) {
        this.engineName = engineName;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getHp() {
        return hp;
    }

    public void setHp(String hp) {
        this.hp = hp;
    }

    @Override
    public String toString() {
        return "engine{" +
                "engineName='" + engineName + '\'' +
                ", fuelType='" + fuelType + '\'' +
                ", hp='" + hp + '\'' +
                '}';
    }
}
