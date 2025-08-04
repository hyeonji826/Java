package lesson07;

import java.util.HashSet;

public class Ex01_Main {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        // 순서 X
        set.add("김사과");
        set.add("반하나");
        set.add("오렌지");
        set.add("이메론");
        set.add("배애리");
        // 중복 데이터
        set.add("김사과");
        set.add("배애리");

        // 중복 데이터는 들어가지 않음
        System.out.println(set);

        // 순서가 없더라도 반복문은 돌릴 수 있음
        System.out.println("출석한 학생 명단: ");
        for(String name : set){
            System.out.println("-"+name);
        }

        System.out.println("오렌지 출석 여부: "+set.contains("오렌지"));
        System.out.println("박수박 출석 여부: "+set.contains("박수박"));

        // JS와 달리 키값이 없기 때문에, value 자체로 꺼냄
        set.remove("이메론");
        for(String name : set){
            System.out.println("-"+name);

        }
    }
}
