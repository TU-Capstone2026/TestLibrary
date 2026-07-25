
import java.util.Scanner;
import javax.print.attribute.standard.PrinterInfo;
import java.util.ArrayList;

public class SearchBook {

    public static void execute(ArrayList<Book> library, Scanner scanner) {
        int num;
        String string;
        boolean isFind = false;
        scanner.nextLine();
        System.out.println("=== 3. 도서검색 ===");
        System.out.println("원하시는 메뉴를 입력해주세요.");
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
                FindById(library,isFind, num);
                break;
            case 2:
                System.out.print("제목 입력: ");
                scanner.nextLine();
                string = scanner.nextLine();
                FindByTitle(library, isFind, string);
                break;
            case 3:
                System.out.print("저자 입력: ");
                scanner.nextLine();
                string = scanner.nextLine();
                FindByAuthor(library, isFind, string);
                break;
            case 0:
                System.out.println("메뉴로 돌아갑니다.");
                break;
            default:
                System.out.println("잘못된 입력입니다. 0~3 사이의 숫자를 입력하세요.");
                break;
        }
        return;
    }

    private static void FindById(ArrayList<Book> library, boolean isFind, int id)
    {
        for(Book book: library)
        {
            if(book.id == id)
            {
                book.printInfo();
                isFind = true;
                break;
            }
        }

        if(!isFind)
        {
            System.out.println("존재하지 않는 책입니다.");
        }
        return;
    }

    private static void FindByTitle(ArrayList<Book> library, boolean isFind, String title)
    {
        for(Book book: library)
        {
            if(book.title.contains(title))
            {
                book.printInfo();
                isFind = true;
                break;
            }
        }

        if(!isFind)
        {
            System.out.println("존재하지 않는 책입니다.");
        }
        return;
    }

    private static void FindByAuthor(ArrayList<Book> library, boolean isFind, String author)
    {
        for(Book book: library)
        {
            if(book.author.contains(author))
            {
                book.printInfo();
                isFind = true;
                break;
            }
        }

        if(!isFind)
        {
            System.out.println("존재하지 않는 책입니다.");
        }
        return;
    }
}
