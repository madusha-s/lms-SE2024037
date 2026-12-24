package lms.model;

public class Magazine extends LibraryItem{
    private String issueNumber;
    public Magazine(String id, String title, String issueNumber){
        super(id, title);
        this.issueNumber = issueNumber;

    }
    @Override
    public double calculateLateFee(int daysLate){
        return daysLate * 5.0;
    }
}
