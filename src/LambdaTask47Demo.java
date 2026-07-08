import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LambdaTask47Demo {
	public static void main(String[] args) {
		try (ExecutorService es = Executors.newFixedThreadPool(2)) {
			for(int i = 1; i <= 5; i++) {
				int taskNo = i;
				es.execute(() -> {
					String name = Thread.currentThread().getName();
					System.out.println("処理" + taskNo + " : " + name);
				});
			}
		}
	}
}
