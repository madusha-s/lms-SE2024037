package lms.model;

import lms.exception.ItemNotAvailableException;

public abstract class LibraryItem implements Loanable {
    private String id;
    private String title;
    private boolean isBorrowed;
    private Member borrower;
    public LibraryItem(String id, String title){
        setTitle(title);
        setId(id);

    }
    public void setTitle(String title) throws IllegalArgumentException{
        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Title cannot be blank");
        }
        else {
            this.title = title;
        }
    }
    public void setId(String id) throws IllegalArgumentException {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ISBN cannot be blank");
        } else {
            this.id = id;
        }
    }
    public void setBorrowed(boolean value){
        this.isBorrowed = value;
    }
    public String getTitle(){
        return title;
    }
    public String getId(){
        return id;
    }
    public boolean isBorrowed(){
        return isBorrowed;
    }
    public abstract double calculateLateFee(int daysLate);
    public String toString() {
        return getClass().getSimpleName() +
                "{id='" + id +
                "', title='" + title +
                "', borrowed=" + isBorrowed + "}";
    }
    @Override
    public void loan(Member member) throws ItemNotAvailableException {
        if(member.getMaxBorrowLimit()== member.getBorrowedCount()){
            System.out.println("Member has reached to max borrow limit.");
            throw new ItemNotAvailableException(member.getName()+" has reached the limit of "+member.getMaxBorrowLimit()+" items");
        }
        else if(isBorrowed){
            throw new ItemNotAvailableException(title+" is already on loan");
        }
        else {
            isBorrowed = true;
            member.incrementBorrowedCount();
            borrower = member;
            System.out.println(title+" loaned to "+member.getName());
        }
    }
    @Override
    public void returnItem() throws ItemNotAvailableException{
        if(!isBorrowed){
            throw new ItemNotAvailableException(title+" is not on a loan.");
        }
        else {
            isBorrowed = false;
            borrower.decrementBorrowedCount();
            borrower = null;
            System.out.println(title+" returned");
        }
    }



}
