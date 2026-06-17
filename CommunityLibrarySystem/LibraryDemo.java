
import java.time.LocalDate;

public class LibraryDemo {

    public static void main(String[] args) {

        Library library = new Library();

        Book book1 = new Book(
                "ISBN101",
                "Java Programming",
                "James Gosling", false
        );

        Book book2 = new Book(
                "ISBN102",
                "Database Systems",
                "Elmasri", false
        );

        Book book3 = new Book(
                "ISBN103",
                "Object Oriented Programming",
                "John Smith", false
        );

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        Member member1 =
                new Member();

        Member member2 =
                new Member();

        library.registerMember(member1);
        library.registerMember(member2);

        System.out.println(
                "LIBRARY STATE BEFORE OPERATIONS"
        );

        System.out.println(library);

        System.out.println(
                "\nBORROWING BOOKS"
        );

        library.lendBook(
                "ISBN101",
                "M001",
                LocalDate.now(),
                LocalDate.now().plusDays(14)
        );

        library.lendBook(
                "ISBN102",
                "M002",
                LocalDate.now(),
                LocalDate.now().plusDays(7)
        );

        library.lendBook(
                "ISBN101",
                "M002",
                LocalDate.now(),
                LocalDate.now().plusDays(10)
        );

        System.out.println(
                "\nRETURNING A BOOK"
        );

        library.returnBook(
                "ISBN101",
                "M001"
        );

        System.out.println(
                "\nBORROWING AGAIN AFTER RETURN"
        );

        library.lendBook(
                "ISBN101",
                "M002",
                LocalDate.now(),
                LocalDate.now().plusDays(10)
        );

        System.out.println(
                "\nLIBRARY STATE AFTER OPERATIONS"
        );

        System.out.println(library);

        System.out.println(
                "\nMEMBER DETAILS"
        );

        System.out.println(member1);
        System.out.println(member2);

        System.out.println(
                "\nBOOK DETAILS"
        );

        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);
    }
}
