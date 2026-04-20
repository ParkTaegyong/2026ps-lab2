package J060.service;

import J060.model.Student;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> list = new ArrayList<>();

    public void add(Student student){
        list.add(student);
    }
}
