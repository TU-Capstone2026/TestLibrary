// 도서 대출 

import java.util.ArrayList;
import java.util.Scanner;

public class BorrowBook {

    public static void execute(ArrayList<Book> library, Scanner scanner) {
        // 1. 대출할 도서 번호 입력
        System.out.print("대출할 도서 번호: ");
        int id = scanner.nextInt();

        // 2. 리스트에서 해당 책 찾기
        Book targetBook = null;
        for (Book book : library) {
            if (book.id == id) {
                targetBook = book;
                System.out.println("제목 : " + targetBook.title + ", 저자 : " + targetBook.author);
                break;
            }
        }

        // 3. 없으면 "존재하지 않는 도서입니다."
        if (targetBook == null) {
            System.out.println("존재하지 않는 도서입니다.\n");
            return;
        }

        // 4. 이미 대출 중인지 확인
        if (targetBook.isBorrowed) {
            System.out.println("이미 대출 중인 도서입니다.\n");
            return;
        }

        // 5. 대출 가능하면 isBorrowed = true
        targetBook.isBorrowed = true;

        // 6. 완료 메시지 출력
        System.out.println("도서 대출이 완료되었습니다.\n");
    }

    /*
    // 단위 테스트용 main
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> library = new ArrayList<>();

        library.add(new Book(1, "테스트1", "베르나르"));
        library.add(new Book(2, "테스트2", "베르베르"));

        while (true) {
            BorrowBook.execute(library, scanner); // 단순 반복이라 Cmd + C로 종료
        }
    }
     */
}
