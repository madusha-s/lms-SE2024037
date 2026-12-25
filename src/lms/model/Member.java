package lms.model;
public class Member implements Comparable<Member>{
    private String memberId;
    private String name;
    private int borrowedCount;
    private int maxBorrowLimit;
    public Member(String memberId, String name, int maxBorrowLimit) throws IllegalArgumentException{
        borrowedCount = 0;
        setName(name);
        setId(memberId);
        this.maxBorrowLimit = maxBorrowLimit;

    }
    public void setId(String memberId) throws IllegalArgumentException{
        if(memberId == null || memberId.isBlank()){
            throw new IllegalArgumentException("Id cannot be null");
        }
        else {
            this.memberId = memberId;
        }
    }
    public void setName(String name) throws IllegalArgumentException{
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be null");
        }
        else {
            this.name = name;
        }
    }

    public void setBorrowedCount(int borrowedCount) throws IllegalArgumentException{
        if(borrowedCount < 0){
            throw new IllegalArgumentException("Count cannot be a negative");
        }
        else {
            this.borrowedCount = borrowedCount;
        }
    }
    public void incrementBorrowedCount(){
        setBorrowedCount(this.borrowedCount + 1);

    }
    public void decrementBorrowedCount(){
        setBorrowedCount(this.borrowedCount - 1);

    }
    public String toString(){
            return "Member{id='" + memberId +
                    "', name='" + name +
                    "', borrowedCount=" + borrowedCount + "}";
    }
    public int getMaxBorrowLimit(){
        return maxBorrowLimit;
    }
    public int getBorrowedCount(){
        return borrowedCount;
    }
    public String getName(){
        return name;
    }
    public String getMemberId(){
        return memberId;
    }
    @Override
    public int compareTo(Member other) {
        return Integer.compare(other.borrowedCount, this.borrowedCount);
    }



}