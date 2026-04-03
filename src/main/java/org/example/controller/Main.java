package org.example.controller;

import org.example.implementations.StrategyImplOne;
import org.example.interfaces.Strategy;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        Context context=new Context();

        Scanner scanner = new Scanner(System.in);
        Map<String,Strategy> cash=new HashMap<>();
        Strategy strategy;
        System.out.println("-------------------------------------------------------");
        System.out.println("-------------------------------------------------------");
        System.out.println("Enter your preferred notification system from the below:");
        System.out.println("-------------------------------------------------------");
        System.out.println("For SMS type One");
        System.out.println("For EMAIL type Two");
        System.out.println("For PUSH type Three");
        System.out.println("For Default type anything");

        String str=scanner.nextLine();
        strategy=cash.get(str);
        if (str==null)) {
            System.out.println("New Strategy Added");
            strategy = (Strategy) Class.forName("org.example.implementations.StrategyImpl"+str).getConstructor().newInstance();

        }

        context.setStrategy(strategy);
        context.sendMessage();

    }

    }
