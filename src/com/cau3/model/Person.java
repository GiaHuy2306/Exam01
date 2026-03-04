package com.cau3.model;

import java.util.Scanner;

public abstract class Person {
    private String id;
    private String name;
    private int age;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public abstract double calculatePoint();
    public abstract void displayInfo();
    public abstract void inputData(Scanner sc);
}
