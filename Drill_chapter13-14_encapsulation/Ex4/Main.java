public class Main {
  void main() {
    BankAccount account = new BankAccount();
    account.deposit(1000);
    account.withdraw(500);
    IO.println("預金：" + account.getBalance());
    account.deposit(0);
    account.withdraw(600);
  }
}
