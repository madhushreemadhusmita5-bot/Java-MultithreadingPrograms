package JavaMultithread;

public class CreateThreadExample {

	public static void main(String[] args) {
		
		System.out.println("Hello World!");
		
//		Thread thread1 = new Thread(() -> 
//		{
//			System.out.println("Thread1 is running!");
//		});
//		
//		thread1.start();
		
		Runnable objRunnable1 = () -> {
			System.out.println("Thread1 is running!");
			System.out.println(Thread.currentThread().getName());
			System.out.println(Thread.currentThread().getState());
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Thread1 is completed!");
				
		};
		
		Runnable objRunnable2 = () -> {
			System.out.println("Thread2 is running!");
			System.out.println(Thread.currentThread().getName());
			System.out.println(Thread.currentThread().getState());
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Thread2 is completed!");
				
		};
		
		Thread thread1 = new Thread(objRunnable1, "Runnable Thread1");
		thread1.setDaemon(true);
		thread1.start();
		
		Thread thread2 = new Thread(objRunnable2, "Runnable Thread2");
		thread2.start();
		System.out.println("Main thread ended");
	}
}
