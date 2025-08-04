package lesson08;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Ex12_Main {
    public static void main(String[] args) throws Exception{
        // 하나의 thread 생성
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<Integer> task = ()-> {
            System.out.println("복잡한 계산 중...");
            Thread.sleep(2000);
            return 42;
        };
        // future를 이용해 return 값을 받아 처리함 + return한 반환값의 자료형만 적어주면 된다.
        Future<Integer> future = executor.submit(task);
        System.out.println("메인 스레드는 다른 작업 중...");
        Integer result = future.get();
        System.out.println("계산 결과: "+result);
        executor.shutdown();
    }
}
