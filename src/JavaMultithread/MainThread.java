package JavaMultithread;

public class MainThread {
	
	public static void main(String[] args) {
		BankAccount bankAcc = new BankAccount();
		Runnable runnable = () -> {
				bankAcc.withdrawral(50);
		};
		
		Thread t1 = new Thread(runnable, "Thread1");
		Thread t2 = new Thread(runnable, "Thread2");
		t1.start();
		t2.start();
	}

}
