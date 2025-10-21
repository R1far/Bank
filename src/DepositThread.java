import java.util.Random;


//Поток для автоматического пополнения банковского счёта

public class DepositThread extends Thread {
    private final Account account;
    private final int depositCount;
    private final Random random = new Random();

    public DepositThread(Account account, int depositCount) {
        this.account = account;
        this.depositCount = depositCount;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < depositCount; i++) {
                // Случайная сумма от 50 до 500 рублей
                double amount = 50 + random.nextDouble() * 450;
                account.deposit(amount);

                // Случайная задержка от 100 до 500 мс
                Thread.sleep(100 + random.nextInt(400));
            }
            System.out.println("Поток пополнения завершён");
        } catch (InterruptedException e) {
            System.out.println("Поток пополнения прерван!");
            Thread.currentThread().interrupt();
        }
    }
}