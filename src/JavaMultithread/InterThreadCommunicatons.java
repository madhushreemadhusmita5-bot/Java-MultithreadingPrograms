package JavaMultithread;

class Resource{
	private int data;
	
	private boolean hasData;
	
	public synchronized void produce(int value) {
		while(hasData) {
			try {
				wait(); // if producer has the data, then no need to produce again wait and release the lock so that consumer can take it.
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		
		data = value;
		hasData = true; 
		System.out.println("Produced : " + value);
		notify(); //notify the consumer to consume the data, as it has the data
	}
	
	public synchronized int consume() {
		while(!hasData) {
			try {
				wait(); // if consumer does not have data, then wait until it has data to consume and release the lock to producer to produce the data.
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		hasData = false;
		System.out.println("Consumed : " + data);
		notify(); // nofify the producer that stop waiting and produce the data as hasData is false
		return data;
	}
}

class Producer implements Runnable{

	private Resource resource;
	
	public Producer(Resource resource) {
		this.resource = resource;
	}

	@Override
	public void run() {
		for(int i=0; i<=10; i++) {
			resource.produce(i);
		}
		
	}
	
}

class Consumer implements Runnable{

	private Resource resource;
	
	public Consumer(Resource resource) {
		this.resource = resource;
	}

	@Override
	public void run() {
		for(int i=0; i<=10; i++) {
			int value = resource.consume();
		}
		
	}
	
}

public class InterThreadCommunicatons {
	public static void main(String[] args) {
		Resource resources = new Resource();
		Thread t1 = new Thread(new Producer(resources));
		Thread t2 = new Thread(new Consumer(resources));
		
		t1.start();
		t2.start();
	}

}

