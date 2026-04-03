package org.example.implementations;

import org.example.interfaces.Strategy;

public class StrategyImplThree implements Strategy {
    @Override
    public void doSomething() {
        System.out.println("==================");
        System.out.println("You are using EMAIL");
        System.out.println("==================");

    }
}
