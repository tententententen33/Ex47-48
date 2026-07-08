import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Review47To48 {
	public static void main(String[] args) {
		Runnable task = () -> {
			System.out.println(Thread.currentThread().getName()
					+ " がタスクを実行しました");
		};

		try (ExecutorService es = Executors.newFixedThreadPool(2)) {
			es.execute(task);
			es.execute(task);
			es.execute(task);
		}

		System.out.println("main: ExecutorService の処理が終わりました");
	}
}