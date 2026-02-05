package JavaExecutorsFramework;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchExample {
	
	public static void main(String[] args) throws InterruptedException {
		
		CountDownLatch latch = new CountDownLatch(3);
		System.out.println("CountDown latch count is " + latch.getCount());
		new Thread(() -> {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(Thread.currentThread().getName());
			latch.countDown();
			System.out.println("CountDown latch count is " + latch.getCount());}).start();
		
		new Thread(() -> {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(Thread.currentThread().getName());
			latch.countDown();
			System.out.println("CountDown latch count is " + latch.getCount());}).start();
		
		new Thread(() -> {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(Thread.currentThread().getName());
			latch.countDown();
			System.out.println("CountDown latch count is " + latch.getCount());}).start();
		latch.await();
		Thread.sleep(2000);
		System.out.println(Thread.currentThread().getName());
	}

}
