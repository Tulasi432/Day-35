package com.codegnan.exceptions;

public class ATM {
private double balance=10000;
private final int pin=1234;
private int pinAttempts=0;
public boolean verifyPin(int enteredPin) throws InvaildAmountException {
	if(enteredPin==pin) {
		pinAttempts=0;
		System.out.println("Accesses Granted");
		return true;
	} else {
		pinAttempts++;
		if (pinAttempts >= 3) {
			throw new InvaildAmountException("Too many incorrect attempts. Access blocked.");
		} else {
			System.out.println("Invalid PIN. Attempts left: " + (3 - pinAttempts));
			return false;
		}
	}
}
public void depoist(double amount) throws InvaildAmountException {
	if (amount <= 0 || amount % 100 != 0) {
		throw new InvaildAmountException("Amount Must be positive and Multiples of 100");
	}
	balance += amount;
	System.out.println("Deposit Succesfull. New Balance is : " + balance);
}
public void withdraw(double amount) throws InvaildAmountException, InsufficientFundsexception {
	if (amount <= 0 || amount % 100 != 0) {
		throw new InvaildAmountException("Amount Must be positive and Multiples of 100");
	}
	if (amount > balance) {
		throw new InsufficientFundsexception("you can't withdraw more than your account balance");
	}
	balance -= amount;
	System.out.println("Withdrawal succesful. new Balance is : " + balance);
}
public void checkBalance() {
	System.out.println("Current balanace : " + balance);
}
}


