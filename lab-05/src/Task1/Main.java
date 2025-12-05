package Task1;

import java.io.File;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int totalWords = 0, totalLines = 0, totalChars = 0;
        long totalProcessingTime = 0;
        String currentFolderPath = System.getProperty("user.dir");
        System.out.println(currentFolderPath);
        File folder = new File(currentFolderPath +"/bunchOfFiles\\");

        if (!folder.exists() || !folder.isDirectory()) {
            System.out.println("The 'bunchOfFiles' folder does not exist!");
            return;
        }

        File[] files = folder.listFiles();
        if (files == null || files.length == 0) {
            System.out.println("No files found in the 'files' folder!");
            return;
        }
        
        SingleThreadReadFile[] threads = new SingleThreadReadFile[files.length];
        
        for (int i = 0; i < files.length; i++) {
            threads[i] = new SingleThreadReadFile(files[i]);
            threads[i].start();
        }

        System.out.println("Scanning files in folder: bunchOfFiles...");
        System.out.println("------------------------------- RESULTS -----------------------------------");

        for (int j = 0; j < files.length; j++) {
            threads[j].join();
            
            System.out.printf("Thread-%d   processed %s: %d words, %d lines, %d characters   in %dms\n",
                j+1,
                threads[j].getFileName(),
                threads[j].getWords(),
                threads[j].getLines(),
                threads[j].getChars(),
                threads[j].getTime());
            
            totalWords += threads[j].getWords();
            totalLines += threads[j].getLines();
            totalChars += threads[j].getChars();
            totalProcessingTime += threads[j].getTime();
        }
        
        System.out.println("---------------------------------------------------------------------------");
        System.out.println("Total files processed: " + threads.length);
        System.out.println("Total word(s): " + totalWords);
        System.out.println("Total line(s): " + totalLines);
        System.out.println("Total character(s): " + totalChars);
        System.out.println("Total processing time: " + totalProcessingTime + "ms");
    }
}
