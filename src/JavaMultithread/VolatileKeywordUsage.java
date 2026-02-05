package JavaMultithread;

class SharedResources{
	
//	public volatile boolean flag;
	
	public boolean flag;

	public synchronized boolean isFlag() {
		return flag;
	}

	public void setFlag(boolean flag) {
		this.flag = flag;
	}

	
}

public class VolatileKeywordUsage {
	
	public static void main(String[] args) {
		SharedResources sharedResource = new SharedResources(); 
		new Thread(() -> {
			try {
				System.out.println("Thread1 started!");
				Thread.sleep(3000);
				System.out.println("Thread1 complted.");
				sharedResource.setFlag(true);
				System.out.println("Flag set to True.");
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}).start();
		
		new Thread(() -> {
			System.out.println("Thread2 started!");
			while (!sharedResource.isFlag()) {
				
			}
			System.out.println("Thread2 complted.");
		}).start();
	}

}
