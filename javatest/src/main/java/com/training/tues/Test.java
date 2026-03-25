package com.training.tues;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
//        Dragon dragon1 = new Dragon("sang", 27, true);
//        dragon1.SprayFire();

//        Animal[] animals = {new Cat("cat1",1), new Dragon("sang", 1,true)};
//        for (Animal animal : animals){
//            if (animal instanceof Dragon){
//                ((Dragon)animal).SprayFire();
//            }
//        }
        ArrayList<String> names = new ArrayList<>();
        names.add("sang");
        names.add("yang");
        System.out.println("ArrayList length:" + names.size());

        System.out.println("The index of yang is: " + names.indexOf("yang"));
        names.add("zhang");
        names.remove("sang");

        for (String name : names){
            System.out.println(names.toString());
        }

        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(new Cat("cat1",1));
        animals.add(new Dragon("sang", 1,true));
        animals.add(new Dragon("yang", 1,true));
        for (Animal animal : animals){
            System.out.println(animal.name);
        }
    }
}
