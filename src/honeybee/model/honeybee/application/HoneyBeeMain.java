package honeybee.application;

import honeybee.model.*;
import java.util.*;

public class HoneyBeeMain {
    public static void main(String[] args) {
        someHoneyBees();      
         arrayOfHoneyBees();   
        collectionOfHoneyBees(); 
    }

    // 5. Jeux d'essai abeilles individuelles
    private static void someHoneyBees() {
        System.out.println("------------------------");
        System.out.println("Some honeybees");
        System.out.println("------------------------");

        HoneyBee queen = new Queen("Mellifera");
        HoneyBee worker1 = new Worker("Maya");
        HoneyBee worker2 = new Worker("Marguerite");
        HoneyBee drone = new Drone("Didier");

        System.out.println(queen.getName() + " " + queen.doYourJob());
        System.out.println(worker1.getName() + " " + worker1.doYourJob());
        System.out.println(worker2.getName() + " " + worker2.doYourJob());
        System.out.println(drone.getName() + " " + drone.doYourJob());

        System.out.println("------------------------");
    }
    private static void arrayOfHoneyBees(){
        System.out.println("------------------");
        System.out.println("Array Of HoneyBee");
        System.out.println("------------------");
        HoneyBee[] honeyBees = new HoneyBee[]{
            new Queen("Mellifera"),
            new Drone("Willy"),
            new Drone("Didier"),
            new Worker("Maya"),
            new Worker("Marguerite"),
            new Worker("Propolis")
        };
        for (int i = 0; i < honeyBees.length; i++) {
            System.out.println(honeyBees[i].getName() + " " + honeyBees[i].doYourJob());
        }
        System.out.println("--------------");
        for (HoneyBee honeyBee : honeyBees) {
            System.out.println(honeyBee.fly());
        }
        System.out.println("-----------------");
    }
    private static void collectionOfHoneyBees(){
        System.out.println("-------------------");
        System.out.println("Collection of honeybees ");
        System.out.println("-------------------");
        java.util.list<HoneyBee> honeyBees = new java.util.ArrayList<>();
        honeyBees.add(new Queen("Mellifera"));
        honeyBees.add(new Drone("Willy"));
        honeyBees.add(new Drone("Didier"));
        honeyBees.add(new Worker("Maya"));
        honeyBees.add(new Worker("Marguerite"));
        honeyBees.add(new Worker("Propolis"));
        for (HoneyBee bee  : honeyBees) {
            System.out.println(bee.getName() + " "+ bee.doYourJob());
            System.out.println(bee.fly());
            
        }

    }












}

