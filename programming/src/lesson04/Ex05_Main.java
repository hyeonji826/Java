package lesson04;

// 캡슐화
class Account{
    // 은닉성
    private int balance=0;

    public void deposit(int amount){
        if(amount > 0) balance+=amount;
    }
    public int getBalance(){
        return balance;
    }
}

public class Ex05_Main {
    public static void main(String[] args) {
        Account account = new Account();
        account.deposit(1000);
        //account.balance = 10000;  -> 은닉성을 가짐
        System.out.println("잔액: " + account.getBalance());
    }
}
