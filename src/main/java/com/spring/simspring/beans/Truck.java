package com.spring.simspring.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Truck {
    private Starter Starter;

    @Autowired
    public Truck(Starter starter) {
        Starter = starter;
    }

    public void start(){
        this.Starter.tuktuk();
        System.out.println("Engine of truck started...");
    }
}
