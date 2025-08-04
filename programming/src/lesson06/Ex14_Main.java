package lesson06;

import java.util.ArrayList;

public class Ex14_Main {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("김사과");
        students.add("반하나");
        students.add("오렌지");

        // 인덱스 1번을 이메론으로 바꿈
        students.add(1,"이메론");
        System.out.println(students);

        for (String name : students) {
            System.out.println("-"+name);
        }

        // 인덱스 2번을 가져옴
        String student = students.get(2);
        System.out.println("\n2번 인덱스의 학생 : " +student);

        // 인덱스 2번을 변경
        students.set(2,"배애리");
        System.out.println("\n수정 후 2번 인덱스의 학생 : " +students.get(2));

        students.remove("이메론");
        System.out.println(students);
        students.remove(0);
        System.out.println(students);

        System.out.println("\n현재 학생 수 : "+students.size());

        System.out.println("\n최종 학생 목록");
        for(int i =0; i<students.size(); i++){
            System.out.println(students.get(i));
        }
    }

}
