import java.util.Scanner;
import java.util.ArrayList;

public class SearchBook{
    public static void execute(ArrayList<Book> library, Scanner scanner){
        int num;
        scanner.nextLine();
        System.out.println("=== 3. 도서검색 ===");
        System.out.println("원하시는 메뉴를 입력해주세요.")
        System.out.println("1. ID로 검색");
        System.out.println("2. 제목으로 검색");
        System.out.println("3. 저자로 검색");
        System.out.println("0. 메뉴로 돌아가기");
        System.out.print(">> ");
        num = scanner.nextInt();

        switch (num) {
            case 1:
                System.out.print("ID 입력: ");
                num = scanner.nextInt();
                FindById(library, num);
                break;
            case 2:

                break;
            case 3:
                break;
            case 0:
                return;
                break;
            default:
                System.out.println("잘못된 입력입니다. 0~3 사이의 숫자를 입력하세요.");
                break;
        }
    }
    private static void FindById(ArrayList<Book> library, int id)
    {
        for(Book book: library)
        {
            if(book.id == id)
            {
                print
            }
        }
    }
}
