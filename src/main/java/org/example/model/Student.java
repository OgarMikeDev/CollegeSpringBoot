package org.example.model;

public class Student extends Human {
    private Long numberContract;

    public Student(String fullName, int age, Long numberContract) {
        super(fullName, age);
        this.numberContract = numberContract;
    }

    /*
    TODO
     Переопределение toString(),
     чтобы при выводе данных о студенте,
     вывелись значения фио, возраста и номера договора
     */
    @Override
    public String toString() {
        return "Fullname: " + getFullName() +
                "\nAge: " + getAge() +
                "\nNumberContract: " + numberContract;
    }
}
