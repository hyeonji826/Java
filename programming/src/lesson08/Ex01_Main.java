package lesson08;

import java.util.Arrays;
import java.util.List;

public class Ex01_Main {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("apple", "banana", "orange","apple");
        System.out.println(fruits);

        /*
            String::toUpperCase
            - 메서드 참조
            s -> s.toUpperCase()와 같은 람다식을 더 간단하게 표현
            String 클래스의 toUpperCase() 인스턴스 메서드를 현재 스트림의 각 요소에 대해 호출 하겠다는 뜻
         */
        fruits.stream()
                .filter(f -> f.startsWith("a"))
                .map(String::toUpperCase)
                .distinct()
                .forEach(System.out::println);
    }
}
