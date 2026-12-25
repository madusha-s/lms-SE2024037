package lms.service;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

import com.sun.jdi.event.ExceptionEvent;
import lms.exception.ItemNotAvailableException;
import lms.exception.MemberNotFoundException;
import lms.model.*;
public class Library {
    private final List<LibraryItem> items = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();

    public void addItem(LibraryItem item) throws IllegalArgumentException {
        items.add(item);
        System.out.println("Added via addItem(LibraryItem) " + item.getTitle());
    }

    public void addItem(Book book) throws IllegalArgumentException {
        items.add(book);
        System.out.println("Added via addItem(Book) " + book.getTitle());
    }

    public void addItem(DVD dvd) throws IllegalArgumentException {
        items.add(dvd);
        System.out.println("Added via addItem(DVD) " + dvd.getTitle());
    }

    public void addMember(Member member) throws IllegalArgumentException {
        members.add(member);
    }

    public List<LibraryItem> getItems() {
        return items;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void listItems() {
        System.out.println("--- Items in the library ---");

        for (LibraryItem item : items) {
            System.out.println(item);
        }
    }

    public void listMembers() {
        System.out.println("--- Registered members ---");

        for (Member member : members) {
            System.out.println(member);
        }
    }

    public void printAllLateFees(int daysLate) {
        for (LibraryItem item : items) {
            System.out.println(item.getTitle() + " : " + item.calculateLateFee(daysLate));
        }
    }

    public void streamIfPossible(LibraryItem item) {
        if (item instanceof DVD dvd) {
            System.out.println("Streaming " + dvd.getTitle() + "(" + dvd.getDurationMinutes() + " min)");
        }
    }

    public void lend(Loanable thing, Member member) throws ItemNotAvailableException {
        thing.loan(member);
    }

    public void reserveIfPossible(LibraryItem item, Member member) {
        if (item instanceof Reservable r) {
            r.reserve(member);

        } else {
            System.out.println(item.getTitle() + " cannot be reserved");
        }
    }
    public void printMembersByActivity(){
        Collections.sort(members);
        for(Member member : members){
            System.out.println(member.getName()+" ("+member.getBorrowedCount()+" borrowed)");
        }

    }
    public Member findMember(String memberId) throws MemberNotFoundException{
        for(Member member : members){
            if(member.getMemberId().equals(memberId)){
                return member;
            }
        }
        throw new MemberNotFoundException(memberId);
    }
    public LibraryItem findItem(String itemId) throws ItemNotAvailableException{
        for(LibraryItem item : items){
            if(item.getId().equals(itemId)){
                return item;
            }
        }
        throw new ItemNotAvailableException("Not found");

    }
    public void borrowItem(String itemId, String memberId) throws ItemNotAvailableException{
        Member relatedMember;
        LibraryItem relatedItem;
        relatedItem = findItem(itemId);
        relatedMember = findMember(memberId);
        relatedItem.loan(relatedMember);
    }
    public void returnItem(String itemId) throws ItemNotAvailableException{
        LibraryItem relatedItem;
        relatedItem = findItem(itemId);
        relatedItem.returnItem();
    }



    }




