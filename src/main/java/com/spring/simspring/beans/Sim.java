package com.spring.simspring.beans;

public class Sim {
    private String name;
    private String number;

    public Sim(String name, String number) {
        this.name = name;
        this.number = number;
    }

    public void calling (){
        System.out.println("Calling via.... Sim "+name);
        System.out.println("Calling via.... Number "+number);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "Sim{" +
                "name='" + name + '\'' +
                ", number='" + number + '\'' +
                '}';
    }
}