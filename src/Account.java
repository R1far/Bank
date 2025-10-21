
public class Account {
    private double balance;

    public Account() {
        this.balance = 0.0;
    }


    //Пополнение баланса на указанную сумму

    public synchronized void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Пополнение: +%.2f₽ | Баланс: %.2f₽%n", amount, balance);
            // Уведомляем все ожидающие потоки о пополнении
            notifyAll();
        }
    }


    //Снятие денег со счёта с ожиданием достаточной суммы

    public synchronized void withdraw(double amount) throws InterruptedException {
        System.out.printf("Попытка снять %.2f₽...%n", amount);

        // Ожидаем, пока баланс не станет достаточным
        while (balance < amount) {
            System.out.printf("Недостаточно средств. Нужно: %.2f₽, Есть: %.2f₽.%n",
                    amount, balance);
            wait();
        }

        balance -= amount;
        System.out.printf("Снятие: -%.2f₽ | Баланс: %.2f₽%n", amount, balance);
    }


    //Получить текущий баланс
    public synchronized double getBalance() {
        return balance;
    }
}