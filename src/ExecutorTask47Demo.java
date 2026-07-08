import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorTask47Demo {
	public static void main(String[] args) {
		try (ExecutorService es = Executors.newFixedThreadPool(3)) {
			for (int i = 1; i <= 8; i++) {
				es.execute(new Task47(i));
			}
		}
	}
}
