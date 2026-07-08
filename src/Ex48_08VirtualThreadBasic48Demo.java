import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Ex48_08VirtualThreadBasic48Demo {
	public static void main(String[] args) {
		try (ExecutorService es = Executors.newVirtualThreadPerTaskExecutor()) {

			for (int i = 1; i <= 5; i++) {
				final int taskNo = i;

				es.execute(() -> {
					System.out.println("タスク" + taskNo + " : "
							+ Thread.currentThread());
				});
			}
		}

		System.out.println("main: 仮想スレッドの処理が終わりました");
	}
}