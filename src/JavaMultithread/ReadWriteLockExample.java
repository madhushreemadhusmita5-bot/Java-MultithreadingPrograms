package JavaMultithread;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockExample {

	private int count = 0;
	private final ReadWriteLock lock = new ReentrantReadWriteLock();
	private final Lock readLock = lock.readLock();
	private final Lock writeLock = lock.writeLock();
	
	public void increment() {
		writeLock.lock();
		try {
			count++;
			Thread.sleep(50);
		}catch(Exception e){
			
		}
		finally {
			writeLock.unlock();
		}
	}
	
	public int getCount() {
		readLock.lock();
		try{
			return count;
		}finally {
			readLock.unlock();
		}
	}
	
	public static void main(String[] args) {
		ReadWriteLockExample readWriteResource = new ReadWriteLockExample();
		
		Runnable task = new Runnable() {
			
			@Override
			public void run() {
				for(int i = 0; i < 10; i++) {
					System.out.println(Thread.currentThread().getName() + " read: " + readWriteResource.getCount());
				}
				
			}
		};
		
		Runnable task1 = new Runnable() {
			
			@Override
			public void run() {
				for(int i = 0; i < 10; i++) {
					readWriteResource.increment();
					System.out.println(Thread.currentThread().getName() + " incremented. ");
				}
				
			}
		};
		
		Thread t1 = new Thread(task1, "Thread1");
		Thread t2 = new Thread(task, "Thread2");
		Thread t3 = new Thread(task, "Thread3");
		
		t1.start();
		t2.start();
		t3.start();
		
		try {
			t1.join();
			t2.join();
			t3.join();
		} catch (InterruptedException e) {
			
		}
		System.out.println("final count: " + readWriteResource.getCount());
	}
}
