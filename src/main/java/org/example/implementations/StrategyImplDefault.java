package org.example.implementations;

import org.example.interfaces.Strategy;

public class StrategyImplDefault implements Strategy {
    @Override
    public void doSomething() {
        System.out.println("==================");
        System.out.println("You are using Default Strategy");
        System.out.println("==================");

    }
}
