package com.encapsulation;

import java.util.Scanner;

public class BankMain {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
		Bank bank=new Bank();
		bank.bankDetails();
		System.out.println("1.Check Balance");
		System.out.println("2.Withdraw");
		System.out.println("3.Deposite");
		System.out.println("4.Exit");

		int choice=0;
		while(choice != 4) {
			System.out.print("Enter the choice -: ");
			choice = scanner.nextInt();
			bank.withdrawandDeposite(choice);
			bank.showBankDetails();
			
		}
		System.out.println("Thank you for visit again ✌️");

		
		scanner.close();
	}
}
