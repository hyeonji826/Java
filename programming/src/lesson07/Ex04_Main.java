package lesson07;

import java.util.Comparator;
import java.util.TreeSet;

class Ex04_Student{
    String name;
    int score;

    public Ex04_Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public String toString() {
        return name+" ("+score+"점)";
    }
}

//

public class Ex04_Main {
    public static void main(String[] args) {
        // 문자의 내림차순
        Comparator<Ex04_Student> comparator = (a,b) ->b.name.compareTo(a.name);
        TreeSet<Ex04_Student> set = new TreeSet<>(comparator);
        set.add(new Ex04_Student("김사과", 90));
        set.add(new Ex04_Student("반하나", 85));
        set.add(new Ex04_Student("오렌지", 95));
        set.add(new Ex04_Student("이메론", 92));
        set.add(new Ex04_Student("배애리", 85));    // 중복점수가 되면 제거됨


        for (Ex04_Student s : set) {
            System.out.println("-"+s);}
    }
}