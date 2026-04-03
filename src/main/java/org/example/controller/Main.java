package org.example.controller;

import org.example.implementations.StrategyImplDefault;
import org.example.implementations.StrategyImplOne;
import org.example.interfaces.Strategy;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) throws Exception {
        Context context=new Context();

        Scanner scanner = new Scanner(System.in);
        Map<String,Strategy> cache=new HashMap<>();
        Strategy strategy;
        System.out.println("-------------------------------------------------------");
        System.out.println("-------------------------------------------------------");
        System.out.println("Enter your preferred notification system from the below:");
        System.out.println("-------------------------------------------------------");
        System.out.println("For SMS type One");
        System.out.println("For EMAIL type Two");
        System.out.println("For PUSH type Three");
        System.out.println("For Default type anything");

        //strategy = cache.get(str);

        while (true) {

            System.out.println("\nEnter strategy (One, Two, Three) or 'exit' to quit:");

            String str = scanner.nextLine().trim();

            if (str.equalsIgnoreCase("exit")) {
                System.out.println("Exiting program...");
                break;
            }

            // Normalize
            str = str.substring(0,1).toUpperCase() + str.substring(1).toLowerCase();

            // Get from cache
            strategy = cache.get(str);

            if (strategy == null) {
                System.out.println("Creating new Strategy: " + str);

                try {
                    strategy = (Strategy) Class
                            .forName("org.example.implementations.StrategyImpl" + str)
                            .getConstructor()
                            .newInstance();
                } catch (Exception e) {
                    System.out.println("Using Default Strategy");
                    strategy = new StrategyImplDefault();
                }

                cache.put(str, strategy);

            } else {
                System.out.println("Reusing existing Strategy: " + str);
            }

            context.setStrategy(strategy);
            context.sendMessage();
        }
        }

    }


