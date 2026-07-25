import java.util.ArrayList;
import java.util.Scanner;
import java.util.Iterator;

public class PrintAllBooks {
    public static void execute(ArrayList<Book> library, Scanner scanner) {
        Iterator<Book> iterator = library.iterator();
        try {
            while (iterator.hasNext()) {
                Book book = iterator.next();
                book.printInfo();
            }
        } catch (Exception e) {
            System.out.printf("Error 002 : Index Over Error");
        }

    }
}