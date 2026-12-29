package workshop.account.entity;

import workshop.account.exception.InsufficientBalanceException;

public class Account extends Object{
	private String custId;
	
	private String acctId;
	
	private int balance;
	
	public Account() {
		System.out.println(this.getClass().getName() + "Account Created");
	}
	
	
	//생상지 중복정의
	public Account(String custId, String acctId, int balance) {
		this.custId = custId;
		this.acctId = acctId;
		this.balance = balance;
	}

	
	
	
	// getter, setter
	public String getCustId() {
		return custId;
	}
	
	public void setCustId(String custId) {
		this.custId = custId;
	}
	
	public String getAcctId() {
		return acctId;
	}
	
	public void setAcctId(String acctId) {
		this.acctId = acctId;
	}
	
	public int getBalance() {
		return balance;
	}
	
	public void deposit(int amount) {
		this.balance += amount;
	}
	
	public void withdraw(int amount) throws InsufficientBalanceException {
		if(amount > this.balance) {
			throw new InsufficientBalanceException("잔액이 부족합니다. 현재 잔액은 = ", this.balance);
		}
		this.balance -= amount;
	}


	//toString overriding
	@Override
	public String toString() {
		return "Account [custId=" + custId + ", acctId=" + acctId + ", balance=" + balance + "]";
	}
	
	
	
	
}
