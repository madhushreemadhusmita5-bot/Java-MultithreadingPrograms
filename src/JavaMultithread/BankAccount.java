package JavaMultithread;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
	
	private int balance = 100;
	private final Lock lock = new ReentrantLock();
	
	public void withdrawral(int amount) {
		System.out.println(Thread.currentThread().getName() + " attempting to withdraw " + amount);
		try {
			if(lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
				System.out.println(Thread.currentThread().getName() + " processing with withdrawal");
				if(balance >= amount) {
					try {
						Thread.sleep(3000);
						balance -= amount;
						System.out.println(Thread.currentThread().getName() + " completed withdrawal amount " + amount + " and remaining balance is : " + balance);
					} catch (InterruptedException e) {
					}finally {
						lock.unlock();
					}
				}else {
					System.out.println("Insuffient balance");
				}
			}else {
				System.out.println(Thread.currentThread().getName() +" Cound not accquire the lock, will try later.");
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
