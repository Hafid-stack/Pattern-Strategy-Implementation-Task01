package org.example.implementations;

import org.example.interfaces.Strategy;

public class StrategyImplOne  implements Strategy {
    @Override
    public void doSomething() {
        System.out.println("==================");
        System.out.println("You are using SMS");
        System.out.println("==================");

    }
}
