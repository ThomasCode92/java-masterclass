package dev.t4s;

import java.util.ArrayList;
import java.util.Objects;

public class Bank {
    private String name;
    private ArrayList<Branch> branches;

    public Bank(String name) {
        this.name = name;
        this.branches = new ArrayList<>();
    }

    public boolean addBranch(String branchName) {
        if (findBranch(branchName) != null) {
            return false;
        }

        branches.add(new Branch(branchName));
        return true;
    }

    public boolean addCustomer(String branchName, String customerName, double initialTransaction) {
        Branch branch = findBranch(branchName);
        return branch != null && branch.newCustomer(customerName, initialTransaction);
    }

    public boolean addCustomerTransaction(String branchName, String customerName, double transaction) {
        Branch branch = findBranch(branchName);
        return branch != null && branch.addCustomerTransaction(customerName, transaction);
    }

    private Branch findBranch(String branchName) {
        for (Branch branch : branches) {
            if (Objects.equals(branch.getName(), branchName)) {
                return branch;
            }
        }
        return null;
    }

    public boolean listCustomers(String branchName, boolean printTransactions) {
        Branch branch = findBranch(branchName);
        if (branch == null) {
            return false;
        }

        System.out.println("Customer details for branch " + branch.getName());
        ArrayList<Customer> customers = branch.getCustomers();
        for (int customerIndex = 0; customerIndex < customers.size(); customerIndex++) {
            Customer customer = customers.get(customerIndex);
            System.out.println("Customer: " + customer.getName() + "[" + (customerIndex + 1) + "]");

            if (printTransactions) {
                System.out.println("Transactions");
                ArrayList<Double> transactions = customer.getTransactions();
                for (int transactionIndex = 0; transactionIndex < transactions.size(); transactionIndex++) {
                    System.out.println("[" + (transactionIndex + 1) + "] Amount " + transactions.get(transactionIndex));
                }
            }
        }

        return true;
    }
}
