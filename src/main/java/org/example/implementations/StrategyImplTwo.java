package org.example.implementations;

import org.example.interfaces.Strategy;

public class StrategyImplTwo implements Strategy {
    @Override
    public void doSomething() {
        System.out.println("==================");
        System.out.println("You are using PUSH");
        System.out.println("==================");

    }
}
