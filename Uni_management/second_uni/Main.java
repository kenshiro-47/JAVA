package Uni_management.second_uni;
import Uni_management.first_uni.*;
class Course extends Department {
     String course_title;
     int credit_hours;
     int enrolled_students;

    Course(String Department_name, int numberOfStudent, int numberOfTeacher, String course_title, int credit_hours, int enrolled_students){
        super(Department_name, numberOfStudent, numberOfTeacher);
        this.course_title= course_title;
        this.credit_hours=credit_hours;
        this.enrolled_students=enrolled_students;       
        
    }
    public void displayCourseInfo() {
        showDepartmentInfo();

        System.out.println("\nCourse Title: " + course_title);
        System.out.println("Credit Hours: " + credit_hours);
        System.out.println("Students Enrolled in this Course: " + enrolled_students);

        // Calculate student-to-faculty ratio
        if (numberOfTeacher > 0) {
            double ratio = (double) numberOfStudent / numberOfTeacher;
            System.out.println("Student-to-Faculty Ratio: " + ratio + " students per faculty");
        } else {
            System.out.println("Faculty count is zero, cannot calculate ratio.");
        }
    
}
}
public class Main {
    public static void main(String[] args) {

        Course course = new Course(
            "Computer Science", 500, 25,
            "Data Structures", 3, 120
        );

        course.displayCourseInfo();
    }
}