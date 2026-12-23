package lms.model;
public class LibraryItem {
    private String id;
    private String title;
    private boolean isBorrowed;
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
    public double calculateLateFee(int daysLate) {
        return daysLate * 10.0;
    }
    public String toString() {
        return getClass().getSimpleName() +
                "{id='" + id +
                "', title='" + title +
                "', borrowed=" + isBorrowed + "}";
    }


}
