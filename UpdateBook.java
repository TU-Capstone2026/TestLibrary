import java.util.Scanner;
import java.util.ArrayList;

public class UpdateBook {
    public static void execute(ArrayList<Book> library, Scanner scanner) {
        System.out.print("수정할 도서의 ID를 입력하세요: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // 개행 문자 제거

        Book bookToUpdate = null;
        
        for (Book book : library) {
            // 수정 1: book.getId() 함수 대신 구조체처럼 book.id 변수에 직접 접근!
            if (book.id == id) { 
                bookToUpdate = book;
                break;
            }
        }

        if (bookToUpdate != null) {
            System.out.print("새로운 제목을 입력하세요: ");
            String newTitle = scanner.nextLine();
            System.out.print("새로운 저자를 입력하세요: ");
            String newAuthor = scanner.nextLine();

            // 수정 2: setTitle(), setAuthor() 함수 대신 변수에 직접 값을 덮어쓰기!
            bookToUpdate.title = newTitle;
            bookToUpdate.author = newAuthor;

            System.out.println("도서 정보가 성공적으로 수정되었습니다.");
        } else {
            System.out.println("해당 ID의 도서를 찾을 수 없습니다.");
        }
    }
}