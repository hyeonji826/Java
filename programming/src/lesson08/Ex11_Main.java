package lesson08;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Ex11_Main {
    public static void main(String[] args) {
        // class method
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for(int i = 1; i <=5; i++){
            int taskId = i;
            executor.submit(()->{
                // 어떻게 동작할 것인가? (=run)
                System.out.println("작업"+taskId+"을 실행 중 (스레드: "+ Thread.currentThread().getName() + ")");
                  try{
                      // 1초 멈췄다가 복원
                      Thread.sleep(1000);
                  }catch(InterruptedException e){
                      // InterruptedException : 프로세스가 진행하는 과정에서 방해가 일어나는데, 이것을 막아주는
                      System.out.println("작업 "+taskId+" 완료");;
                  }
            });
        }
        executor.shutdown();
    }
}
