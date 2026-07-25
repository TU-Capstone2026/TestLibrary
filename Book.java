public class Book {
    int id;                 
    String title;           
    String author;          
    boolean isBorrowed;     

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }
//책 정보 출력 메서드
    public void printInfo() {
            System.out.println("--------------------------------");
            System.out.println("ID        : " + id);
            System.out.println("제목      : " + title);
            System.out.println("저자      : " + author);
            System.out.println("대출 상태 : " + (isBorrowed ? "대출 중" : "대출 가능"));
            System.out.println("--------------------------------");
        }
}