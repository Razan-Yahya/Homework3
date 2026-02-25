import java.util.*;

public class LibraryBookTracker {

    public static void main(String[] args) throws Exception {

        List<Book> catalog = new ArrayList<>();

        Thread fileThread = new Thread(
            new FileReaderTask(args[0], catalog)
        );

        Thread opThread = new Thread(
            new OperationAnalyzerTask(args[1], catalog)
        );

        fileThread.start();
        fileThread.join();

        opThread.start();
        opThread.join();

        System.out.println("\nFinal Catalog Status:");
        for (Book book : catalog) {
            System.out.println(book);
        }
    }
}
