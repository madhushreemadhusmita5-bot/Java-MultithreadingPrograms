package JavaExecutorsFramework;

import java.util.ArrayList;
import java.util.List;

public class VirtualThreadExample {
public static void main(String[] args) throws InterruptedException {
	final int numberOfThreads = 20_000;
	List<Thread> threadList = new ArrayList<>();
	
	for(int i = 0; i < numberOfThreads; i++) {
//		Thread t1 = new Thread(() -> {
//			System.out.println("Fetching Data from API");
//			try {
//				Thread.sleep(1000);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//			System.out.println("Data fetched");
//		});
		
		Thread t1 = Thread.ofVirtual().unstarted(() -> {
			System.out.println("Fetching Data from API");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Data fetched");
		});
		
		t1.setDaemon(true);
		t1.setName("Thread "+i);
		t1.start();
		System.out.println(String.format("Thread number %s", i));
		threadList.add(t1);
		
		for(Thread t : threadList) {
			t.join();
			System.out.println(t.getName() + " completed");
		}
	}
}
}
