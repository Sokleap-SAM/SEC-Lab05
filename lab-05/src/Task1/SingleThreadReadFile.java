package Task1;

import java.io.File;
import java.io.IOException;

public class SingleThreadReadFile extends Thread {
    private File file;
    public int countwords = 0, countLines = 0, countChars = 0;
    private long processingTime = 0;
    
    public SingleThreadReadFile(File file) {
        this.file = file;
    }

    @Override
    public void run() {
        long startTime = System.currentTimeMillis();
        try {
            var lines = java.nio.file.Files.readAllLines(file.toPath());
            countLines = lines.size();
            for (String line : lines) {
                countwords += line.split("\\s|,|\\.").length;
                countChars += line.length();
            }
            processingTime = System.currentTimeMillis() - startTime;
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    public int getWords() { return countwords; }
    public int getLines() { return countLines; }
    public int getChars() { return countChars; }
    public long getTime() { return processingTime; }
    public String getFileName() { return file.getName(); }
}
