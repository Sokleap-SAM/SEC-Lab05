package Task3;

import java.util.Random;

class PageDownloader implements Runnable {
    private String url;
    private static final Random random = new Random();

    public PageDownloader(String url) {
        this.url = url;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        
        System.out.println("[" + threadName + "] Downloading: " + url);

        try {
            int downloadTime = random.nextInt(5001); 
            Thread.sleep(downloadTime);
            System.out.println("[" + threadName + "] Finished: " + url + " in " + (downloadTime / 1000.0) + "s");
        } catch (InterruptedException e) {
            System.out.println("[" + threadName + "] interrupted: " + url + " (Timeout/Shutdown)");
            Thread.currentThread().interrupt();
        }
    }
}