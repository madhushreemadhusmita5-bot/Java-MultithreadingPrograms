package JavaExecutorsFramework;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class ExecutorServiceExamples {

	/**
	 * @param args
	 * @throws InterruptedException
	 */
	/**
	 * @param args
	 * @throws InterruptedException
	 */
	/**
	 * @param args
	 * @throws InterruptedException
	 */
	public static void main(String[] args) throws InterruptedException {
//		ExecutorService executor = Executors.newSingleThreadExecutor();  // means it uses a single thread for whole task
//		ExecutorService executor = Executors.newFixedThreadPool(3);  // means we have fixed the thread number to 3, only 3 threads be used to perform the task
																			// first the 3 threads will perform once the threads are free or idle threads will gets chance to perform.
		ExecutorService executor = Executors.newCachedThreadPool();  //Creates a thread pool that creates new threads as needed, but will reuse previously constructed 
																		//threads when they are available. If no existing thread is available, a new thread will be created and added to the pool. 
																		//Threads that have not been used for sixty seconds are terminated and removed from the cache
		
		
		for(int i=1; i<10; i++){
			int finalI = i;
//			executor.submit(()-> {                                          //submit(runnable) used when you do not return anything.
//				System.out.println("result of factorial "+ finalI +" by thread "+
//			Thread.currentThread().getName()+" is "+factorial(finalI));});
			try {
//				Future<Long> future = executor.submit(new Callable<Long>() {
//
//					@Override
//					public Long call() throws Exception {
//						return factorial(finalI);
//					}
//
//				}); 
//				Object result = future.get();
				Object result = executor.submit(() -> {  return factorial(finalI);}).get();  // above callable code changed to lambda expression of callable.
																							//submit(callable) used when we want to return something.
//				future.cancel(true);
				System.out.println("result of factorial "+ finalI +" by thread "+
						Thread.currentThread().getName()+" is "+ result);
			} catch (InterruptedException | ExecutionException | CancellationException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		executor.shutdown();  //To terminate the threads inside the ExecutorService you call its shutdown() method. 
								//The ExecutorService will not shut down immediately, 
							//but it will no longer accept new tasks, and once all threads have finished current tasks, 
							//the ExecutorService shuts down.
		//executor.shutdownNow(); //Attempts to stop all actively executing tasks, 
								//halts the processing of waiting tasks, and returns a list of the tasks that were awaiting execution. 
		executor.awaitTermination(5, TimeUnit.SECONDS); //Blocks until all tasks have completed execution after a shutdown request,
															//or the timeout occurs, or the current thread is interrupted, whichever happens first.
															//returns true if this executor terminated and false if the timeout elapsed before termination
		
		System.out.println("Processed task successfully");
	}
	
	private static long factorial(int n) {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		long result = 1;
		for(int i=1; i<=n; i++) {
			result *= i;
		}
		return result;
	}
}
