package JavaMultithread;

import java.util.concurrent.atomic.AtomicInteger;

class SharedCounter{
//	private int count;
//	
//	public synchronized void increment() {  // four ways to use synchronized keyword to resolve race condition, 
//															// static and synchronized //synchronized with this // synchronized in method signature
////		synchronized(this) {
//			count++;
////		}
//	}  
//
//	public int getCount() {
//		return count;
//	}
//	
//	// Another way to resolve race condition is using Atomic classes.
	private AtomicInteger count = new AtomicInteger(0);
	
	public void increment() {
		count.incrementAndGet();
	}
	
	public int getCount() {return count.get();}
}

public class AtomicOperation {

	public static void main(String[] args) {
		SharedCounter counter = new SharedCounter();
		new Thread(() -> {
			System.out.println("Thread1 Started.");
			for(int i=0; i < 50000; i++) {
				counter.increment();
			}
			System.out.println("Thread1 Completed.");
		}).start();
		
		new Thread(() -> {
			System.out.println("Thread2 Started.");
			for(int i=0; i < 50000; i++) {
				counter.increment();
			}
			System.out.println("Thread2 Completed.");
			System.out.println("Final Count:"+ counter.getCount());
		}).start();
		
//			System.out.println("Final Count:"+ counter.getCount());
	}
}
