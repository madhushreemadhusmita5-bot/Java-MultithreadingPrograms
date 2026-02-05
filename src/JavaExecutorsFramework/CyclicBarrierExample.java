package JavaExecutorsFramework;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierExample {

	public static void main(String[] args) throws InterruptedException, BrokenBarrierException {
		
		CyclicBarrier barrier = new  CyclicBarrier(3, () ->{System.out.println("The Thread can execute this runnable task");});
		System.out.println("This returns the no. of parties required to trip this barrier is " + barrier.getParties());

		new Thread(() -> {
			System.out.println(Thread.currentThread().getName());
				try {
					System.out.println("The no. of parties waiting at the barrier is " + barrier.getNumberWaiting());
					barrier.await();
				} catch (InterruptedException | BrokenBarrierException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		}).start();
		
		new Thread(() -> {
			System.out.println(Thread.currentThread().getName());
				try {
					System.out.println("The no. of parties waiting at the barrier is " + barrier.getNumberWaiting());
					barrier.await();
				} catch (InterruptedException | BrokenBarrierException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		}).start();
		
		new Thread(() -> {
			System.out.println(Thread.currentThread().getName());
				try {
					System.out.println("The no. of parties waiting at the barrier is " + barrier.getNumberWaiting());
					barrier.await();
				} catch (InterruptedException | BrokenBarrierException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		}).start();
		Thread.sleep(5000);
		barrier.reset();
		System.out.println("The main thread is starting the execution " + Thread.currentThread().getName());
	}
}
