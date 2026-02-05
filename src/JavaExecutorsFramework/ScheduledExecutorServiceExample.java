package JavaExecutorsFramework;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorServiceExample {

	public static void main(String[] args) {
		ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
//		scheduler.scheduleAtFixedRate(() ->{System.out.println("Task executed after delay of 5 secs.");},5, 5, TimeUnit.SECONDS);
		scheduler.scheduleWithFixedDelay(() ->{System.out.println("Task executed after delay of 5 secs.");},5, 5, TimeUnit.SECONDS);
		scheduler.schedule(() -> scheduler.shutdown(), 20, TimeUnit.SECONDS);
	}
}
