package com.training.tues;

public class Dragon extends Animal{
    public Boolean isFlaging;


    public Dragon(String name, int age, Boolean isFlaging) {
        super(name, age);
        this.isFlaging = isFlaging;
    }
    public void SprayFire(){
        if (isFlaging){
            System.out.println("Dragon name: "  + this.name + ", it can sprayFire");
        } else {
            System.out.println("can not sprayFire");
        }

    }
    @Override
    public String toString(){
        return "Dragon { name: " + this.name + "age: " + this.age + "is it SprayFire: ";
    }
}
