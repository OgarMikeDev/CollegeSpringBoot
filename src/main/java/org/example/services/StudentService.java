package org.example.services;

import org.example.model.Human;
import org.example.model.Student;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class StudentService {

    public void addStudent(Map<String, String> map) {
        String fullName = "";
        int age = -1;
        Long numberContract = -1L;
        for (Map.Entry<String, String> entryStudent : map.entrySet()) {
            String nameVariable = entryStudent.getKey();
            String valueVariable = entryStudent.getValue();

            if (nameVariable.equals("fullName")) {
                fullName = valueVariable;
            } else if (nameVariable.equals("age")) {
                age = Integer.parseInt(valueVariable);
            } else if (nameVariable.equals("numberContract")) {
                numberContract = Long.parseLong(valueVariable);
            }

            Student studentForAdding = new Student(fullName, age, numberContract);
            Human.addHuman(studentForAdding);
            System.out.println(studentForAdding + " добавлен");
        }
    }
}
