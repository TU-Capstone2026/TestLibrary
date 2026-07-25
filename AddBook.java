import java.util.ArrayList;
import java.util.Scanner;

public class AddBook {
    public static void execute(ArrayList<Book> library, Scanner scanner) {
        // 버퍼 초기화 ( 더미 데이터 )
        scanner.nextLine();

        try {           
            // 도서 이름 등록
            System.out.print("Enter the title of the book: ");
            String title = scanner.nextLine();

            // 도서의 저자 등록
            System.out.print("Enter the author of the book: ");
            String author = scanner.nextLine();

            // 도서 목록에 추가
            library.add(new Book(library.size() + 1, title, author));

            // 임시 출력
            System.out.printf("Sucess Add library : id : %d , title : %s author : %s",
                                library.get(library.size() - 1).id,
                                library.get(library.size() - 1).title, 
                                library.get(library.size() - 1).author);
        }
        catch (Exception e){
            System.out.print("Error 001 : Scan Error (wrong type keyword)");
        }
    }
}