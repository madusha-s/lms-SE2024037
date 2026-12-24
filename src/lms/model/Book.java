package lms.model;
public class Book extends LibraryItem implements Reservable {
    private String author;
    private String reservedBy;
    public Book(String title, String author, String isbn) throws IllegalArgumentException {
        super(isbn, title);
        setAuthor(author);

    }

    public String getAuthor(){
        return author;
    }
    public void setAuthor(String author) throws IllegalArgumentException {
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be blank");
        } else {
            this.author = author;
        }
    }
    @Override
    public void reserve(Member m){
        reservedBy = m.getName();
        System.out.println(getTitle()+" reserved by for "+reservedBy);
    }
    @Override
    public void cancelReservation(){
        System.out.println("Reservation canceled for "+reservedBy);
        reservedBy = null;
    }
    @Override
    public double calculateLateFee(int daysLate){
        return daysLate * 10.0;

    }












}