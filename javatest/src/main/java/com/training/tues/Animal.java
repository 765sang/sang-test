package com.training.tues;

public abstract   class Animal {
    public String name;
    public int age;
    protected boolean isvegetarian;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isIsvegetarian() {
        return isvegetarian;
    }

    public void setIsvegetarian(boolean isvegetarian) {
        this.isvegetarian = isvegetarian;
    }
}
