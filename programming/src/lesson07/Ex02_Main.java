package lesson07;

import java.util.TreeSet;

public class Ex02_Main {
    public static void main(String[] args) {
        TreeSet<String> set = new TreeSet<>();
        // 가나다 순으로 오름차순
        set.add("김사과");
        set.add("반하나");
        set.add("오렌지");
        set.add("이메론");
        set.add("배애리");

        // 중복 데이터
        set.add("김사과");

        System.out.println(set);

        for (String name : set) {
            System.out.println("-"+name);
        }

        System.out.println("오렌지보다 앞에 오는 이름 찾기: "+set.lower("오렌지"));
        System.out.println("오렌지보다 뒤에 오는 이름 찾기: "+set.higher("오렌지"));
    }
}
