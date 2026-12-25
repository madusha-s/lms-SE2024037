package lms;
import lms.model.*;
import lms.exception.*;
import lms.service.Library;
public class Main{
    public static void attempt(Library library, String itemId, String memberId) {

        try {
            library.borrowItem(itemId, memberId);
        }
        catch (ItemNotAvailableException e) {
            System.out.println("Cannot borrow: " + e.getMessage());
        }
        catch (MemberNotFoundException e) {
            System.out.println("Unknown member: " + e.getMemberId());
        }
        finally {
            System.out.println("   (attempt finished: item "
                    + itemId + ", member " + memberId + ")");
        }
    }
    public static void attemptReturn(Library library, String itemId) {

        try {
            library.returnItem(itemId);
        }
        catch (ItemNotAvailableException e) {
            System.out.println("Cannot return: " + e.getMessage());
        }
        finally {
            System.out.println("   (attempt finished: item "
                    + itemId + ")");
        }
    }
    public static void main(String[] args) {
        Library library = new Library();
        Book b1 = new Book("Harry Potter and the Philosopher's Stone", "J. K. Rowling", "ISBN 9780747532743");
        Book b5 = new Book("sample1", "sampleauthor1","ISBN sample1");
        Book b3 = new Book("sample3", "sampleauthor3","ISBN sample3");
        Book b4 = new Book("sample4", "sampleauthor4","ISBN sample4");
        Magazine m1 = new Magazine("M0001", "Forbes", "166444");
        DVD d1 = new DVD("0001", "The Big Bang Theory", 90);
        library.addItem(d1);
        library.addItem(b1);
        library.addItem(m1);
        library.addItem(b5);
        library.addItem(b3);
        library.addItem(b4);
        library.addMember(new Student("STU0001", "Chethana Sandaruwani"));
        library.addMember(new Staff("STA0001", "Havanna Winter"));
        attempt(library, "ISBN 9780747532743", "STU0001"); // Success
        attempt(library, "ISBN 9780747532743", "STA0001"); // Already on loan
        attempt(library, "M0001", "STA0002"); // Unknown member
        attempt(library, "C0001", "STA0001"); // Unknown item
        attemptReturn(library, "M0001"); // Returning something not on a loan
        attempt(library, "ISBN sample1", "STU0001" );
        attempt(library, "ISBN sample3", "STU0001" );
        attempt(library, "ISBN sample4", "STU0001" );
        attemptReturn(library, "ISBN sample1" );
        attempt(library, "ISBN sample4", "STU0001" );

        try {
            Book b2 = new Book("B002", " ", "Someone");
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        attemptReturn(library, "ISBN 9780747532743"); // freeing a slot









    }
}