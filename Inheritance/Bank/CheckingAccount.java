package Inheritance.Bank;
class CheckingAccount extends BankAccount {
    double withdrawalLimit;
    void displayAccountType() {
        System.out.println("Checking Account");
    }
}