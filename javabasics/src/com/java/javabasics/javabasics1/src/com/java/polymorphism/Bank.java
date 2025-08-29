package com.java.polymorphism;

public class Bank {
	//innerclass 1
	public class savingAccount1{
		void msg(){
			System.out.println("I am account");
		}
	}
    //innerclass 2
	public class RecurringAccount2{
		void msg(){
			System.out.println("I Am account 2");
		}
	}
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Bank b = new Bank();
     Bank.savingAccount1 obj1 = b.new savingAccount1();
     Bank.RecurringAccount2 obj2=b.new RecurringAccount2();
     obj1.msg();
     obj2.msg();
	}

}
