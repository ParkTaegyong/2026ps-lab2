package J060;

import J060.model.Student;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //추가
        ArrayList<Student> students = new ArrayList<Student>();

        students.add(new Student("홍길동", "22300333"));
        students.add(new Student("고길동", "22300333"));
        //출력
        System.out.println(students.size());
        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i).toString());
        }

    }
}
