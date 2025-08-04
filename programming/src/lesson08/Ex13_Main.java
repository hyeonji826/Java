package lesson08;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Ex13_Main {
    public static void main(String[] args) throws InterruptedException{
        ExecutorService executor = Executors.newFixedThreadPool(3);

        List<Callable<String>> tasks = List.of(
                ()->{Thread.sleep(500); return "사과";},
                ()->{Thread.sleep(300); return "바나나";},
                ()->{Thread.sleep(700); return "포도";}
        );
        List<Future<String>> futures = executor.invokeAll(tasks);

        for(Future<String> f : futures){
            try{
                System.out.println("결과: "+f.get());
            }catch(ExecutionException e){
                System.out.println("작업 중 예외 발생: "+e.getCause());
            }
        }
        executor.shutdown();
    }
}
