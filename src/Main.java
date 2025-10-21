
public class Main {
    public static void main(String[] args) {
        System.out.println("Банковское приложение\n");

        // Создаём банковский счёт
        Account account = new Account();

        // Запускаем поток для пополнения счёта (10 пополнений)
        DepositThread depositThread = new DepositThread(account, 10);
        depositThread.start();

        try {
            // снятие 1000 рублей
            System.out.println("Попытка снять 1000₽");
            account.withdraw(1000.0);

            // снятие 500 рублей
            System.out.println("\nПопытка снять 500₽");
            account.withdraw(500.0);

            // Ждём завершения потока пополнения
            depositThread.join();

            // Выводим итоговый баланс
            System.out.println("\nИтоговый результат");
            System.out.printf("Остаток на балансе: %.2f₽%n", account.getBalance());

        } catch (InterruptedException e) {
            System.err.println("Операция прервана: " + e.getMessage());
            Thread.currentThread().interrupt();
        }

        System.out.println("\nПриложение завершено");
    }
}