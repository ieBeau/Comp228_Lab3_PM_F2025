package com.pm.lab3;

public class SavingsAccount_PM extends BankAccount_PM {

	public SavingsAccount_PM(String accountNumber, double initialBalance) {
		super(accountNumber, initialBalance);
	}
	
	@Override
	public void withdraw(double amount) {
		if (getBalance() - amount < 50) {
			System.out.println("      Withdrawal denied. Minimum balance of $50 must be maintained.");
			return;
		}

		super.withdraw(amount);
	}
}
