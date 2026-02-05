package JavaMultithread;

public class ThreadLocalExample {
	
	public static void main(String[] args) {
		ThreadLocal<Long> requestTheread = new ThreadLocal<>();
//		Long userId = 123456L;
//		Long userId1 = 56789L;
//		
//		Thread thread1 = new Thread(() -> {
//			System.out.println("thread1 started with userid- "+userId);
//			requestTheread.set(userId);
//			System.out.println("thread1 logic started with threadlocal var- "+requestTheread.get());
//			requestTheread.remove();
//			System.out.println("thread1 logic completed- "+requestTheread.get());
//		});
//		
//		Thread thread2 = new Thread(() -> {
//			System.out.println("thread2 started with userid- "+userId1);
//			requestTheread.set(userId1);
//			System.out.println("thread2 logic started with threadlocal var- "+requestTheread.get());
//			requestTheread.remove();
//			System.out.println("thread2 logic completed- "+requestTheread.get());
//		});
//		
//		thread1.start();
//		thread2.start();
		
		InheritableThreadLocal<String> inheritableThreadLocal = new InheritableThreadLocal<>();
		Thread thread3 = new Thread(() -> {
			inheritableThreadLocal.set("Inheritable Thread");
			requestTheread.set(12458L);
			Thread thread4 = new Thread(() -> {
				System.out.println("thread3 logic started with inheritable threadlocal var- "+inheritableThreadLocal.get());
				System.out.println("thread3 logic started with threadlocal var- "+requestTheread.get());
				inheritableThreadLocal.remove();
				requestTheread.remove();
			});
			thread4.start();
			
		});
		thread3.start();
	}

}
