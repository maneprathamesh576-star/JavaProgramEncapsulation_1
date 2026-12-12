package com.encapsulation;

import java.util.Scanner;

public class Bank {
	Scanner scanner = new Scanner(System.in);

	private double balance;
	private String accountHolderName;
	private long accountNumber;
	private String accountType;
	private int pin;

	public void setAccountHolderName(String n) {
		accountHolderName = n;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setBalance(double b) {
		balance = b;
	}
	public double getBalance() {
		return balance;
	}
	public void setAccountNumber(long n) {
		accountNumber = n;
	}
	public long getAccountNumber() {
		return accountNumber;
	}
	public void setAccountType(String t) {
		accountType = t;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setPin(int p) {
		pin = p;
	}

	public int getPin() {
		return pin;
	}

	public void bankDetails() {
		System.out.print("Account Holder Name -: ");
		setAccountHolderName(scanner.next());

		System.out.print("Account Number -: ");
		setAccountNumber(scanner.nextLong());

		System.out.print("Account Type(saving/current) -: ");
		setAccountType(scanner.next());

		System.out.print("Bank balance -: ");
		setBalance(scanner.nextDouble());

		System.out.print("Enter pin : ");
		setPin(scanner.nextInt());
	}

	public void withdrawandDeposite(int choice) {
		
		pin();
		switch (choice) {
		case 1:
			getBalance();
			break;
		case 2:
			System.out.print("Withdraw amount -: ");
			double amount = scanner.nextDouble();

			if (amount <= 0) {
				System.out.println("Invalid amount!!");
			} else if (amount > getBalance()) {
				System.out.println("Insufficient balance : " + getBalance());
			} else {
				if (getAccountType().equalsIgnoreCase("saving")) {
					if ((getBalance() - amount) >= 500) {
						setBalance(getBalance() - amount);
						System.out.println("Withdrawal successful remaining balance : " + getBalance());
					} else {
						System.out.println("Saving Account  minimum balance -: 500 /-");
						
					}
				} else if (getAccountType().equalsIgnoreCase("current")) {
					if ((getBalance() - amount) >= 1000) {
						setBalance(getBalance() - amount);
						System.out.println("Withdrawal successful current balance: " + getBalance());

					} else {
						System.out.println("Current Account minimum balance -: 1000 /-");
					}
				} else {
					System.out.println("Invalid Account Type!");
				}
			}
			break;

		case 3:
			System.out.print("Deposite amount : ");
			double deposite = scanner.nextDouble();
			if (deposite > 0) {
				balance = (getBalance() + deposite);
			}
			break;
		case 4:
			System.out.println("Thank you for banking with us!");
			break;
		default:
			System.out.println("Invalid choice");
			break;
		}
	}
	
	public void pin() {
		System.out.print("Enter PIN to access account: ");
		int enterpin = scanner.nextInt();
		boolean forgetUsed = false;
		int attempt = 3;
		while (attempt > 0) {
			if (enterpin == getPin()) {
				return;
			} else {
				attempt--;

				if (attempt == 0) {
					break;
				}

				if (attempt == 1 && !forgetUsed) {
					forgetUsed = true;
					System.out.println("1. Forgot PIN");
					System.out.println("2. Try PIN again");
					System.out.print("Choose an option: ");
					int ch = scanner.nextInt();

					switch (ch) {
					case 1:
						System.out.print("Enter your new PIN: ");
						setPin(scanner.nextInt());
						attempt = 3;
						System.out.println("PIN updated");
						System.out.println("Enter PIN :");
						enterpin = scanner.nextInt();
						break;

					case 2:
						System.out.print("Enter PIN: ");
						enterpin = scanner.nextInt();
						break;

					default:
						System.out.println("Invalid choice !!!");
						enterpin = scanner.nextInt();
						break;
					}
				} else {
					System.out.print("Re-enter PIN: ");
					enterpin = scanner.nextInt();
				}
			}
		}
		System.out.println("Account Blocked in 24 Hours !!!");
	}

	public void showBankDetails() {
		System.out.println("-----------------------------------------------------");
		System.out.println("Account Holder Name       -: " + getAccountHolderName());
		System.out.println("Account Number            -: " + getAccountNumber());
		System.out.println("Account Type              -: " + getAccountType());
		System.out.println("bank balance  💸          -: " + balance);
		System.out.println("-----------------------------------------------------");
		
		    
	}


}
