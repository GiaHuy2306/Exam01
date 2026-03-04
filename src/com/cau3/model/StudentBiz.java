package com.cau3.model;

import java.util.Scanner;

public class StudentBiz extends Person{
    private double marketingScore;
    private double salesScore;

    public void setSalesScore(double salesScore) {
        this.salesScore = salesScore;
    }

    public void setMarketingScore(double marketingScore) {
        this.marketingScore = marketingScore;
    }

    @Override
    public double calculatePoint() {
        return  (marketingScore + salesScore) / 2;
    }

    @Override
    public void displayInfo() {
        System.out.println("Sinh viên Biz: ");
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
        System.out.print("Marketing Score: ");
        double marketingScore = Double.parseDouble(sc.nextLine());
        setMarketingScore(marketingScore);
        System.out.print("Sales score: ");
        double salesScore = Double.parseDouble(sc.nextLine());
        setSalesScore(salesScore);
    }
}
