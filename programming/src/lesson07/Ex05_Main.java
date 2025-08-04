package lesson07;

import java.util.HashMap;
import java.util.Map;

public class Ex05_Main {
    public static void main(String[] args) {
        HashMap<String, Integer> scoreMap = new HashMap<>();
        // scoreMap.put(Key, Value);
        // Key는 중복 X , Value 중복 O
        scoreMap.put("김사과", 90);
        scoreMap.put("반하나", 85);
        scoreMap.put("오렌지", 95);
        scoreMap.put("이메론", 88);
        scoreMap.put("배애리", 92);


        // System.out.println(scoreMap.entrySet());
        // {반하나=85, 이메론=88, 김사과=90, 오렌지=95, 배애리=92}

        // alt + enter --> import 실행
        // entrySet : 전체 key,value를 가져오는 함수
        for(Map.Entry<String,Integer> entry:scoreMap.entrySet()){
            // 키 = 값
            System.out.println(entry.getKey() + ": " + entry.getValue()+"점");
        }

        String name = "오렌지";
        System.out.println(name + "의 점수 : "+scoreMap.get(name)+"점");

        // 동일한 key를 넣으면 현재 넣은 value 값으로 업데이트 됨.
        scoreMap.put("김사과",100);
        System.out.println("김사과의 점수 수정 후: "+scoreMap.get("김사과")+"점" );

        // 삭제
        scoreMap.remove("반하나");
        for(Map.Entry<String,Integer> entry:scoreMap.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue()+"점");
        }

        System.out.println("전체 학생 수: "+scoreMap.size()+"명");
    }
}
