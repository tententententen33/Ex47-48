
public class Task47 implements Runnable {
	private final int taskNo;
	
	public Task47(int taskNo) {
		this.taskNo = taskNo;
	}
	
	@Override
	public void run() {
		String threadName = Thread.currentThread().getName();
		System.out.println("タスク" + taskNo + "開始: " + threadName);
		try {
			Thread.sleep(300);
		}catch(InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		System.out.println("タスク" + taskNo + "終了: " + threadName);
	}
}