package lms.model;
public class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean isBorrowed;
    public Book(String title, String author, String isbn) throws IllegalArgumentException {
        isBorrowed = false;
        setTitle(title);
        setAuthor(author);
        setIsbn(isbn);
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public String getIsbn(){
        return isbn;
    }
    public boolean isBorrowed(){
        return isBorrowed;
    }
    public void setTitle(String title) throws IllegalArgumentException{
        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Title cannot be blank");
        }
        else {
            this.title = title;
        }
    }
    public void setAuthor(String author) throws IllegalArgumentException {
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be blank");
        } else {
            this.author = author;
        }
    }
    public void setIsbn(String isbn) throws IllegalArgumentException {
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN cannot be blank");
        } else {
            this.isbn = isbn;
        }
    }
    public void setBorrowed(boolean value){
        this.isBorrowed = true;
    }
    public String toString(){
        return "Book{title='" + title +
                "', author='" + author +
                "', isbn='" + isbn +
                "', borrowed=" + isBorrowed + "}";
    }










}