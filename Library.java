import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }
    public void addBook(Book book) {
        books.add(book);
    }
    public void registerMember(Member member) {
        members.add(member);
    }
    public Book searchByTitle(String title) {
        for(Book book : books) {
            if(book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public void lendBook(String memberId, String isbn) {
        Member member = null;
        for(Member m : members) {
            if(m.getMemberId().equals(memberId)) {
                member = m;
                break;
            }
        }
        Book book = null;
        for(Book b : books) {
            if(b.getIsbn().equals(isbn)) {
                book = b;
                break;
            }
        }
        if (member == null) {
            System.out.println(" Member not found. ");
            return;
        }
        if(book == null) {
            System.out.println(" Book not found. ");
            return;
        }
        if (!book.isAvailable()) {
           System.out.println(" Sorry, book " + book.getTitle() + " is already on loan. "); 
           return;
        }
        Loan loan = new Loan(member, book, "2024-01-01", "2024-01-15");
        member.addLoan(loan);
        book.setAvailable(false);
        System.out.println("Book '" + book.getTitle() + "' lent to " + member.getName());
    }
    
    public void returnBook(String isbn) {
        for(Book book : books){
            if (book.getIsbn().equals(isbn)) {
                if (book.isAvailable()) {
                    System.out.println(" Book was not on loan. ");
                    return;
                }
                book.setAvailable(true);
                System.out.println(" Book " + book.getTitle() + " returned successfully. ");
                return;
            }
        }
        System.out.println(" Book not found. ");
    }
    @Override
    public String toString() {
        return " Library[Books = " + books.size() + ", Members = " + members.size() + "]";
    }
}
