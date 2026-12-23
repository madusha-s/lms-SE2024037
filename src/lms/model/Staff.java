package lms.model;
public class Staff extends Member{
    private static final int limit = 10;
    public Staff(String staffId, String name){
        super(staffId, name, limit);


    }
}
