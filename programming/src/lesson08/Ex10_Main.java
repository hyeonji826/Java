package lesson08;

class Ex10_Counter{
    private int count=0;

    public synchronized void increment(){
        count ++;
    }
    public int getCount(){
        return count;
    }
}

public class Ex10_Main {
    public static void main(String[] args) throws InterruptedException {
        Ex10_Counter counter = new Ex10_Counter();
        Runnable task = ()->{
            for(int i = 0;i<10000;i++){
                counter.increment();
            }
        };
        Thread th1 = new Thread(task);
        Thread th2 = new Thread(task);
        th1.start();
        th2.start();
        // 프로그램 끝날 때까지 join 으로 main이 끝나지 않고 강제로 계속 돌아가게 됨.
        // 오류가 나면 main 에다가 throw InterruptedException을 날리면 해결됨
        th1.join();
        th2.join();
        System.out.println("최종 카운트: "+counter.getCount());
        // 최종 결과가 2만이 나와야하는데 나오지 않는 이유는 method가 동시에 불려지면서 카운트할 때, 싱크가 맞지 않아서 이다.

    }
}
