package JavaExecutorsFramework;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class MultiplyInteger{
	int a;
	int b;
	
	public int multiply(int a, int b) {
		int multiResult = a*b;
		return multiResult;
	}
}

public class fixedThreadPoolExample {
	public static void main(String[] args) {
		MultiplyInteger mutiInteger = new MultiplyInteger();
		
		ExecutorService executor = Executors.newFixedThreadPool(2);
		
//-------------------creating callable tasks without lambda expressions
//		Callable<Integer> task1 = new Callable<Integer>() {
//			
//			@Override
//			public Integer call() throws Exception {
//				// TODO Auto-generated method stub
//				return mutiInteger.multiply(3, 2);
//			}
//		};
//		
//		Callable<Integer> task2 = new Callable<Integer>() {
//			
//			@Override
//			public Integer call() throws Exception {
//				// TODO Auto-generated method stub
//				return mutiInteger.multiply(4, 5);
//			}
//		};
//		Callable<Integer> task3 =new Callable<Integer>() {
//			@Override
//			public Integer call() throws Exception {
//				return mutiInteger.multiply(8, 5);
//			}
//		};
		
		//-------------------creating callable tasks without lambda expressions
		
		//------------------ThreadPoolExecuter Example --------------------------
		
//		BlockingQueue<Runnable> queue = new LinkedBlockingQueue<>();
//		try {
//			queue.put(() -> {System.out.println(Thread.currentThread().getName());});
//			queue.put(() -> {System.out.println(Thread.currentThread().getName());});
//			queue.put(() -> {System.out.println(Thread.currentThread().getName());});
//			queue.put(() -> {System.out.println(Thread.currentThread().getName());});
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		ExecutorService threadPoolExecutor = new ThreadPoolExecutor(1, 3, 3000, TimeUnit.MILLISECONDS, queue);
//		threadPoolExecutor.execute(() -> {
//			System.out.println("ThreadPoolExecutotrs");
//
//			try {
//				Thread.sleep(2000);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}});
//		threadPoolExecutor.shutdown();
		
		//------------------ThreadPoolExecuter Example --------------------------
		
		
		//-------------------creating callable tasks with lambda expressions
		Set<Callable<Integer>> allTasks = new HashSet<Callable<Integer>>();
		allTasks.add(() -> {return mutiInteger.multiply(3, 2);});
		allTasks.add(() -> {return mutiInteger.multiply(4, 5);});
		allTasks.add(() -> {return mutiInteger.multiply(8, 5);});
		try {
			List<Future<Integer>> futures = executor.invokeAll(allTasks);     //invokeAll takes collection of callable task,returning a list of 
																			//Futures holding their status and results when all complete
			for(Future<Integer> future : futures) {
				System.out.println("Multiplied Results " +future.get());
			}
//			Integer result = executor.invokeAny(allTasks);					//invokeAny takes collection of callable task,returning result of any 
																			//callable task.
//			System.out.println("Multiplied Result" + result);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch (ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		executor.shutdown();
	}
	

}
