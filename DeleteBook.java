import java.util.Scanner;
import java.util.ArrayList;

public class DeleteBook {
    public static void execute(ArrayList<Book> library, Scanner scanner) {
        System.out.print("삭제할 도서의 ID를 입력하세요: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // 개행 문자 제거

        Book bookToDelete = null;

        for (Book book : library) {
            // book.id 변수에 직접 접근하여 삭제할 책을 찾음
            if (book.id == id) { 
                bookToDelete = book;
                break;
            }
        }

        if (bookToDelete != null) {
            // 핵심: ArrayList의 remove 기능!
            library.remove(bookToDelete);
            System.out.println("도서가 성공적으로 삭제되었습니다.");
        } else {
            System.out.println("해당 ID의 도서를 찾을 수 없습니다.");
        }
    } // execute 메서드 닫기
} // DeleteBook 클래스 닫기