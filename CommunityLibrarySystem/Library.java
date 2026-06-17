import java.time.LocalDate;
import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public void lendBook(String isbn,
                         String memberID,
                         LocalDate borrowDate,
                         LocalDate dueDate) {

        Book selectedBook = null;
        Member selectedMember = null;

        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                selectedBook = book;
                break;
            }
        }

        for (Member member : members) {
            if (member.getMemberID().equals(memberID)) {
                selectedMember = member;
                break;
            }
        }

        if (selectedBook == null) {
            System.out.println("Book not found.");
            return;
        }

        if (selectedMember == null) {
            System.out.println("Member not found.");
            return;
        }

        if (!selectedBook.isAvailable()) {
            System.out.println("This book is already on loan.");
            return;
        }

        Loan loan = new Loan(
            selectedMember,
            selectedBook,
            borrowDate,
            dueDate
        );

        selectedMember.getLoans().add(loan);
        selectedBook.setAvailable(false);

        System.out.println("Book borrowed successfully.");
    }

    public void returnBook(String isbn,
                           String memberID) {

        Member selectedMember = null;

        for (Member member : members) {
            if (member.getMemberID().equals(memberID)) {
                selectedMember = member;
                break;
            }
        }

        if (selectedMember == null) {
            System.out.println("Member not found.");
            return;
        }

        Loan loanToRemove = null;

        for (Loan loan : selectedMember.getLoans()) {
            if (loan.getBook().getIsbn().equals(isbn)) {
                loanToRemove = loan;
                break;
            }
        }

        if (loanToRemove == null) {
            System.out.println("Loan record not found.");
            return;
        }

        loanToRemove.getBook().setAvailable(true);
        selectedMember.getLoans().remove(loanToRemove);

        System.out.println("Book returned successfully.");
    }

    @Override
    public String toString() {
        return "Library has " +
                books.size() +
                " books and " +
                members.size() +
                " members.";
    }
}