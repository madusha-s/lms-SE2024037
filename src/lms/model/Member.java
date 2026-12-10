package lms.model;
public class Member{
    private String memberId;
    private String name;
    private int borrowedCount;
    public Member(String memberId, String name) throws IllegalArgumentException{
        borrowedCount = 0;
        setName(name);
        setId(memberId);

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
    public String toString(){
            return "Member{id='" + memberId +
                    "', name='" + name +
                    "', borrowedCount=" + borrowedCount + "}";
        }

}