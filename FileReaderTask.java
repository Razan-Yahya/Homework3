import java.io.*;
import java.util.*;

public class FileReaderTask implements Runnable {

    private String fileName;
    private List<Book> catalog;

    public FileReaderTask(String fileName, List<Book> catalog) {
        this.fileName = fileName;
        this.catalog = catalog;
    }

    @Override
    public void run() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String title = parts[0];
                String author = parts[1];
                int copies = Integer.parseInt(parts[2]);

                catalog.add(new Book(title, author, copies));
            }

            br.close();
            System.out.println("Catalog loaded successfully.");
        } catch (Exception e) {
            System.out.println("Error reading catalog file.");
        }
    }
}
