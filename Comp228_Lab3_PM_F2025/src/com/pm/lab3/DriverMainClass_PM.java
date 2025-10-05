package com.pm.lab3;

import java.util.Scanner;

public class DriverMainClass_PM {

	public static void main(String[] args) {
		
		try {
			System.out.println("\nWelcome to the Lab 3 Bank Account System - By Pierre Moreau");
			System.out.println("===========================================================");

			Scanner scanner = new Scanner(System.in);

			SavingsAccount_PM[] accounts = new SavingsAccount_PM[3];

			// Create 3 Objects with dynamic inputs from user.
			for (int i = 0; i < accounts.length; i++) {
				String account = String.format("%05d", i + 1);

				System.out.println("\nAccount: " + account);
				System.out.print("   Initial Balance: $");

				double initialBalance = scanner.nextDouble();

				accounts[i] = new SavingsAccount_PM(account, initialBalance);
			}

			// Run 1 - Deposits and New Balances
			System.out.println("\n=================== Run 1 - Deposits ===================");
			for (int i = 0; i < accounts.length; i++) {
				System.out.println("\nAccount: " + accounts[i].getAccountNumber());
				System.out.println("   Balance: $" + String.format("%,.2f", accounts[i].getBalance()));
				System.out.print("   Deposit: $");
				double depositAmount = scanner.nextDouble();

				accounts[i].deposit(depositAmount);

				System.out.println("   New Balance: $" + String.format("%,.2f", accounts[i].getBalance()) + "\n");
			}

			// Run 2 - Withdrawals and New Balances
			System.out.println("\n================== Run 2 - Withdrawals =================");
			for (int i = 0; i < accounts.length; i++) {
				System.out.println("\nAccount: " + accounts[i].getAccountNumber());
				System.out.println("   Balance: $" + String.format("%,.2f", accounts[i].getBalance()));
				System.out.print("   Withdraw: $");
				double withdrawalAmount = scanner.nextDouble();

				accounts[i].withdraw(withdrawalAmount);

				System.out.println("   New Balance: $" + String.format("%,.2f", accounts[i].getBalance()) + "\n");
			}


			// Run 3 - Withdrawals and New Balances
			System.out.println("\n================== Run 3 - Withdrawals =================");
			for (int i = 0; i < accounts.length; i++) {
				System.out.println("\nAccount: " + accounts[i].getAccountNumber());
				System.out.println("   Balance: $" + String.format("%,.2f", accounts[i].getBalance()));
				System.out.print("   Withdraw: $");
				double withdrawalAmount = scanner.nextDouble();

				accounts[i].withdraw(withdrawalAmount);

				System.out.println("   New Balance: $" + String.format("%,.2f", accounts[i].getBalance()) + "\n");
			}

			scanner.close();

		} catch (Exception e) {
			System.out.println("An error occurred: " + e.getMessage());
		}

	}
}
