package lms;
import lms.model.*;
import lms.service.Library;
public class Main{
    public static void main(String[] args) {
        Library library = new Library();
        Book b1 = new Book("Harry Potter and the Philosopher's Stone", "J. K. Rowling", "ISBN 9780747532743");
        Magazine m1 = new Magazine("M0001", "Forbes", "166444");
        DVD d1 = new DVD("0001", "The Big Bang Theory", 90);
        library.addItem(d1);
        library.addItem(b1);
        library.addItem(m1);
        library.addMember(new Student("STU0001", "Chethana Sandaruwani"));
        library.addMember(new Staff("STA0001", "Havanna Winter"));
        library.lend(b1, library.getMembers().getFirst());
        library.lend(b1, library.getMembers().getLast());
        library.lend(d1, library.getMembers().getLast());
        library.lend(m1, library.getMembers().getLast());
        library.reserveIfPossible(b1, library.getMembers().getLast());
        library.reserveIfPossible(d1, library.getMembers().getLast());
        library.printMembersByActivity();




    }
}