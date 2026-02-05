package JavaExecutorsFramework;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class CompletableFutureExample {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		MultiplyInteger mutiInteger = new MultiplyInteger();
		
		ExecutorService executor = Executors.newFixedThreadPool(3);
		
		CompletableFuture<Integer> completableFuture = CompletableFuture.supplyAsync(() -> {
			return mutiInteger.multiply(3, 2);
		});
		CompletableFuture<Integer> completableFuture1 = CompletableFuture.supplyAsync(() -> {
			return mutiInteger.multiply(4, 5);
		});
		CompletableFuture<Integer> completableFuture2 = CompletableFuture.supplyAsync(() -> {
			return mutiInteger.multiply(4, 5);
		});
		
		completableFuture.thenCombine(completableFuture1, (result1, result2) -> result1 + " and " + result2)
		.thenAccept(System.out::println);
		
		List<Integer> numbers1 = Arrays.asList(2,3,6);
		List<Integer> numbers2 = Arrays.asList(4,5,7);
		
//		List<CompletableFuture<Integer>> multiFutures = numbers1.stream()
//				.map(num1 -> CompletableFuture.supplyAsync(() -> {mutiInteger.multiply(num1, numbers2.get(numbers1.indexOf(num1)))}, 
//						executor)).collect(Collectors.toList());
		List<CompletableFuture<Integer>> multiFutures = numbers1.stream().map(num1 -> CompletableFuture.supplyAsync(() -> {
			return mutiInteger.multiply(num1, numbers2.get(numbers1.indexOf(num1)));
		}, executor)).collect(Collectors.toList());
		
		CompletableFuture<Void> allCompletableFuture = CompletableFuture.allOf(multiFutures.toArray(new CompletableFuture[0]));
		CompletableFuture<List<Integer>> finalResult = allCompletableFuture.thenApply(v -> 
				multiFutures.stream().
				map(CompletableFuture::join).collect(Collectors.toList()));
		List<Integer> res = finalResult.get();
		System.out.println("Final Multiplcation result: "+ res);
				
				
	}
}
