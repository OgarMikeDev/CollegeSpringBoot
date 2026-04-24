package org.example.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Human {
    private String fullName;
    private int age;
    private static List<Human> humanList = new ArrayList<>();

    public Human(String fullName, int age) {
        this.fullName = fullName;
        this.age = age;
    }

    public static void addHuman(Human humanForAdding) {
        humanList.add(humanForAdding);
    }

    public static List<Human> getHumanList() {
        return humanList;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Human{" +
                "fullName='" + fullName + '\'' +
                ", age=" + age +
                '}';
    }
}
