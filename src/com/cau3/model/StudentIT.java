package com.cau3.model;

import java.util.Scanner;

public class StudentIT extends Person{
    private double javaCore;
    private double htmlScore;

    public void setHtmlScore(double htmlScore) {
        this.htmlScore = htmlScore;
    }

    public void setJavaCore(double javaCore) {
        this.javaCore = javaCore;
    }

    @Override
    public double calculatePoint() {
        return (javaCore * 2 + htmlScore) / 3;
    }

    @Override
    public void displayInfo() {
        System.out.println("Sinh viên IT: ");
        System.out.println("ID: " + getId() + " | Name: " + getName() + " | Age: " + getAge() + " | Score: " +calculatePoint());
    }

    @Override
    public void inputData(Scanner sc) {
        System.out.print("ID: ");
        String id = sc.nextLine();
        setId(id);
        System.out.print("Name: ");
        String name = sc.nextLine();
        setName(name);
        System.out.print("Age: ");
        int age = Integer.parseInt(sc.nextLine());
        setAge(age);
        System.out.print("Java Core: ");
        double core = Double.parseDouble(sc.nextLine());
        setJavaCore(core);
        System.out.print("HTML Score: ");
        double htmlScore = Double.parseDouble(sc.nextLine());
        setHtmlScore(htmlScore);
    }
}
