package Mini_Pro_1;
import java.io.*;
import java.util.*;
public class BankService {
private static final String FILE_NAME="accounts.dat";
public void saveAccount(BankAccount account) {
	List<BankAccount> accounts=loadAccounts();
	accounts.add(account);
	saveToFile(accounts);
}
public void saveAccount(List<BankAccount> accounts) {
	saveToFile(accounts);
}
private void saveToFile(List<BankAccount> accounts) {
	try(ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(FILE_NAME))){
		oos.writeObject(accounts);
	}
	catch(Exception e) {
		e.printStackTrace();
	}
}
public List<BankAccount> loadAccounts(){
	try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(FILE_NAME))){
		return (List<BankAccount>) ois.readObject();
	}
	catch(Exception e) {
		return new ArrayList<>();
	}
}
public BankAccount findAccount(int accNo) {
	for(BankAccount acc:loadAccounts()) {
		if(acc.getAccountNumber()==accNo) {
			return acc;
		}
	}
	return null;
}
	

}

