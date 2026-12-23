package lms.model;

public class Student extends Member{
    private static final int limit = 3;
    public Student(String studentId, String name){
        super(studentId, name, limit);


    }
}
