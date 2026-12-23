package dev.t4s;

public class Main {

    public static void main(String[] args) {

        Customer bob = new Customer("Bob S", 1000.00);
        System.out.println(bob);

        Bank bank = new Bank("Bank of Java");
        bank.addNewCustomer("Jane A", 500.00);
        System.out.println(bank);

        bank.addTransaction("Jane A", -10.25);
        bank.addTransaction("jane A", -75.01);
        bank.printStatement("Jane A");

        bank.addNewCustomer("bob s", 25);
        bank.addTransaction("Bob S", 100);
        bank.printStatement("Bob S");
    }
}
