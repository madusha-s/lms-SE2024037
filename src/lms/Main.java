package lms;
import lms.model.Book;
import lms.model.Member;
import lms.service.Library;
public class Main{
    public static void main(String[] args) {
        Library library = new Library();
        try{
            library.addBook(new Book("Harry Potter and the Philosopher's Stone", "J. K. Rowling", "ISBN 9780747532743"));
            library.addBook(new Book("Dune Messiah", null,"ISBN 0593098234"));
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            library.addMember(new Member("0001","Chethana Sandaruwani"));
            library.addMember(new Member("0002","Nethmi Nishadi"));
            library.addMember(new Member("0003","Havanna Winter"));
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        library.listBooks();
        library.listMembers();


    }
}