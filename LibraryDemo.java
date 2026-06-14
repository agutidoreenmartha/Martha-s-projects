public class LibraryDemo {
    public static void main(String[] args) {
        Library library = new Library();

        Book book1 = new Book("978-001", "Clean Code" , "Robert Martin");
        Book book2 = new Book("978-002", "Java Programming" , "James Gosling");
        Book book3 = new Book("978-003", "The Progmatic Programmer");

        Member member1 = new Member("M001" , "Martha");
        Member member2 = new Member("M002" , "David");

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.registerMember(member1);
        library.registerMember(member2);

        System.out.println("\n```````BEFORE```````");
        System.out.println(library);
        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);
        System.out.println(member1);
        System.out.println(member2);

        System.out.println("\n```````LENDING```````");
        library.lendBook("M001", "978-001");
        library.lendBook("M002", "978-002");
        library.lendBook("M001", "978-003");

        System.out.println("\n```````REJECTED LOAN```````");
        library.lendBook("M002", "978-001");

        System.out.println("\n```````RETURNING```````");
        library.returnBook("978-001"); 

        System.out.println("\n```````AFTER```````");
        System.out.println(library);
        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);
        System.out.println(member1);
        System.out.println(member2);
    }
}
