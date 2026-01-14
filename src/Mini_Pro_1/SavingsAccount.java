package Mini_Pro_1;

public class SavingsAccount extends BankAccount{
public SavingsAccount(int accNo,String name,double balance) {
	super(accNo,name,balance);
}
@Override
public void deposit(double amount) {
	balance+=amount;
	System.out.println("AMount Deposited Successfully");
	
}

@Override
public void withdraw(double amount) {
	if(balance>=amount) {
		balance-=amount;
		System.out.println("Amount Withdrawn Successfully");
		
	}
	else {
		System.out.println("Insufficient Balance");
	}
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
