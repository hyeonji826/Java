package lesson08;

class Ex06_MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("스레드 실행 중" + Thread.currentThread().getName());
    }
}

public class Ex06_Main {
    public static void main(String[] args) {
        Ex06_MyThread t1 = new Ex06_MyThread();
        t1.start();
    }
}
