package JavaMultithread;

class Example1{
	
	public synchronized void last() {
		System.out.println("Inside Example1 class last() method.");
	}
	
	public synchronized void d1(Example2 b) {
		System.out.println("Thread1 start execution of Example1 class d1() method.");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Trying to call Example2 class last() method");
		b.last();
		
	}
	
}

class Example2{
	
	public synchronized void last() {
		System.out.println("Inside Example2 class last() method");
	}
	
	public synchronized void d2(Example1 a) {
		System.out.println("Thread2 start execution of Example2 class d2() method.");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Trying to call Example1 class last() method");
		a.last();
		
	}
	
	
}

public class DeadlockExample extends Thread{
	
	Example1 e1 = new Example1();
	Example2 e2 = new Example2();
	
	public void m1() {
		this.start();
		try {
			this.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		e1.d1(e2);
	}
	
	public void run() {
		e2.d2(e1);
	}
	
	public static void main(String[] args) {
		
		DeadlockExample example = new DeadlockExample();
		example.m1();
	}

	
}
