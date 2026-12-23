package lms.model;
public class Book extends LibraryItem {
    private String author;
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












}