package Task3;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main3 {

    private static final int TOTAL_PAGES = 20;
    private static final int MAX_WAIT_SECONDS = 210;

    public static void main(String[] args) throws InterruptedException {
        long fixedTime, cachedTime, singleTime;
        System.out.println("==========STARTING==========\n");

        fixedTime = runSimulation("FixedThreadPool(Size 4)",
                Executors.newFixedThreadPool(4),
                TOTAL_PAGES);

        cachedTime = runSimulation("CachedThreadPool(Dynamic Size)",
                Executors.newCachedThreadPool(),
                TOTAL_PAGES);

        singleTime = runSimulation("SingleThreadExecutor(Size 1)",
                Executors.newSingleThreadExecutor(),
                TOTAL_PAGES);

        displaySummary(fixedTime, cachedTime, singleTime);
    }

    private static long runSimulation(String poolName, ExecutorService executor, int totalTasks)
            throws InterruptedException {
        long startTime = System.currentTimeMillis();

        System.out.println("\n" + poolName + " Starting:");

        for (int i = 1; i <= totalTasks; i++) {
            String url = "https://example.com/page-" + i;
            Runnable downloader = new PageDownloader(url);
            executor.submit(downloader);
        }

        executor.shutdown();

        try {
            if (!executor.awaitTermination(MAX_WAIT_SECONDS, TimeUnit.SECONDS)) {
                System.err.println(poolName + " TIMEOUT: Pool did not terminate in time.");
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        System.out.println("\n" + poolName + " Finished");
        return duration;
    }

    private static void displaySummary(long fixedTime, long cachedTime, long singleTime) {
        System.out.println("\n\n====================RESULT====================");
        System.out.printf("1. FixedThreadPool (Size 4) Finished in: %10.3f s\n", fixedTime / 1000.0);
        System.out.printf("2. CachedThreadPool Finished in: %10.3f s**\n", cachedTime / 1000.0);
        System.out.printf("3. SingleThreadExecutor Finished in: %10.3f s\n", singleTime / 1000.0);
        System.out.println("==============================================\n");
    }
}