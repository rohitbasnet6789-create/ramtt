package work7;
public class Main {
    public static void main(String[] args) {

        BankAccount BA_1 = new BankAccount(123456, 1000000.0, "Saksham Manandar");
        BankAccount BA_2 = new BankAccount(12345789, 200000.0, "Ram krishna");

        BA_1.deposit(5000);
        BA_1.withdraw(2000);
        BA_1.current_balance();

        BA_2.deposit(300000);
        BA_2.withdraw(40000);
        BA_2.current_balance();
    }
}
