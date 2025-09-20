package Uni_management.first_uni;

public class Department {
    protected String Department_name;
    protected int numberOfStudent;
    protected int numberOfTeacher;
    public Department(String Department_name, int numberOfStudent, int numberOfTeacher){
        this.Department_name=Department_name;
        this.numberOfStudent=numberOfStudent;
        this.numberOfTeacher=numberOfTeacher;
    }
    protected void showDepartmentInfo(){
        System.out.println("Department name: "+Department_name+"\nNumber of Student: "+numberOfStudent+"\nNumber of Teachers: "+numberOfTeacher);
        
    }
}
