import java.io.*;
import java.util.*;

public class OperationAnalyzerTask implements Runnable {

    private String fileName;
    private List<Book> catalog;

    public OperationAnalyzerTask(String fileName, List<Book> catalog) {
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

                String operation = parts[0];
                String title = parts[1];

                for (Book book : catalog) {
                    if (book.getTitle().equals(title)) {
                        if (operation.equals("BORROW")) {
                            book.borrowBook();
                        } else if (operation.equals("RETURN")) {
                            book.returnBook();
                        }
                    }
                }
            }

            br.close();
            System.out.println("Operations processed successfully.");
        } catch (Exception e) {
            System.out.println("Error processing operations file.");
        }
    }
}