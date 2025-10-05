package com.pm.lab3;

public class BankAccount_PM {
	
	private final String accountNumber;
	private double balance;

	public BankAccount_PM(String accountNumber, double initialBalance) {
		if (initialBalance < 0) throw new IllegalArgumentException("Initial balance must be positive.");

		this.accountNumber = accountNumber;
        this.balance = Math.round(initialBalance * 100.0) / 100.0;
	}


	public void deposit(double amount) {
		if (amount < 0) throw new IllegalArgumentException("Deposit amount must be positive.");

		balance += Math.round(amount * 100.0) / 100.0;
	}

	public void withdraw(double amount) {
		if (amount < 0) throw new IllegalArgumentException("Withdrawal amount must be positive.");
		if (amount > balance) throw new IllegalArgumentException("Insufficient funds.");

		balance -= Math.round(amount * 100.0) / 100.0;
	}

	public double getBalance() {
		return balance;
	}

	public String getAccountNumber() {
		return accountNumber;
	}
}
