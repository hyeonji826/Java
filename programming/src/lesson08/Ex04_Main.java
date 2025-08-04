package lesson08;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "학생 이름: " + name + ", 나이: " + age;
    }
}

public class Ex04_Main {
    public static void main(String[] args) {
        Student s = new Student("김사과", 20);
        try (FileOutputStream fos = new FileOutputStream("student.ser"); ObjectOutputStream oos = new ObjectOutputStream(fos);) {
            oos.writeObject(s);// 직렬화
            System.out.println("객체를 파일에 저장했습니다.");
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}