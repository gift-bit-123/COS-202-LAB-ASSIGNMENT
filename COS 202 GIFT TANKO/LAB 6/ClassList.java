//GIFT TANKO
//CIS/CSC/25/110
//TASK 6.6

/*
 * A simple class to represent a list of students.
 */

public class ClassList {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Avery",   58),
            new Student("Kehinde",   65),
            new Student("Grace",   61),
            new Student("Dave",   56),
            new Student("Angie",     53),
            new Student("Faith",   72),
            new Student("Magdalene",   98),
            new Student("Haven",   20),
            new Student("Jay",     65),
            new Student("bolanle",    21)
        };

        if (students.length == 0) {
            System.out.println("No students.");
            return;
        }

        // Highest — single pass, no Math.max needed
        Student top = students[0];
        int sum = 0;
        for (Student s : students) {
            sum += s.getScore();
            if (s.getScore() > top.getScore()) {
                top = s;
            }
        }

        double average = (double) sum / students.length;

        System.out.println("Top student: " + top);
        System.out.println("Average:     " + String.format("%.2f", average));
    }
}