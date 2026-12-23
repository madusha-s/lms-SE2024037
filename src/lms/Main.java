package lms;
import lms.model.*;
import lms.service.Library;
public class Main{
    public static void main(String[] args) {
        Library library = new Library();
        Book b1 = new Book("Harry Potter and the Philosopher's Stone", "J. K. Rowling", "ISBN 9780747532743");
        Book b2 = new Book("Dune Messiah", "Frank Herbert","ISBN 0593098234");
        DVD d1 = new DVD("0001", "The Big Bang Theory", 90);
        library.addItem(d1);
        library.addItem(b1);
        library.addItem(b2);
        library.addMember(new Student("STU0001", "Chethana Sandaruwani"));
        library.addMember(new Staff("STA0001", "Havanna Winter"));
        library.printAllLateFees(3);
        library.streamIfPossible(d1);
        library.streamIfPossible(b1);





    }
}