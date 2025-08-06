package week10;
import java.util.ArrayList;
import java.util.Arrays;

public class Classroom {
    String[] students = {"Seda", "Alis", "Kaan", "Julia"};
    public static void main(String[] args) {
        Classroom  classMembers = new Classroom();
        System.out.println("num of the students in class is: "+classMembers.students.length);

        String[] recievedStudents = classMembers.getStudents();
        System.out.println(Arrays.toString(recievedStudents));

        ArrayList<String> courseList = new ArrayList<>();
        String course1 = "Java", course2 = "Math", course3 = "Finance", course4 = "Chemistry";
        courseList.add(course1);
        courseList.add(course2);
        courseList.add(course3);
        courseList.add(course4);
        System.out.println(courseList);
        System.out.println(courseList.get(1));
        courseList.set(1, "Software");
        System.out.println(courseList.indexOf("Math"));
        courseList.remove(0);
        courseList.remove("Chemistry");
        System.out.println(courseList);
    }
    public String[] getStudents(){
        return students;
    }
}
