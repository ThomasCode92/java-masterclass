package dev.t4s;

import java.util.ArrayList;

public record Customer(String name, ArrayList<Double> transactions) {

    public Customer(String name, double initialDeposit) {
        this(name, new ArrayList<>(500));
        transactions.add(initialDeposit);
    }

    @Override
    public String toString() {
        return String.format("%s (%s)", name, transactions);
    }
}
