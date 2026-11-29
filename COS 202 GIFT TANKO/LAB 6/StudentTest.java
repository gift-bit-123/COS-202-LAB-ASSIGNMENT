//GIFT TANKO
//CIS/CSC/25/110
//TASK 6.2

/*
 * A simple class to represent a student.
 */

public class StudentTest {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Gift", 75),
            new Student("Faith", 35),
            new Student("Favour", 96),
            new Student("Kehinde", 62),
            new Student("Aisha",   43)
        };

        for (Student s : students) {
            System.out.println(s);   // calls toString() implicitly
        }
    }
}