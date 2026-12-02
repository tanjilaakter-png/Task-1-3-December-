import java.util.Arrays;

public class Task1 {

    // Fields
    private String name;
    private int grade;

    // Constructor
    public Task1(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for grade
    public int getGrade() {
        return grade;
    }

    // Override toString() method
    @Override
    public String toString() {
        return name + " (" + grade + ")";
    }

    // Main method
    public static void main(String[] args) {

        // Create an array of Student objects
        Task1[] students = {
            new Task1("Marta", 82),
            new Task1("Jonas", 95),
            new Task1("Ieva", 71),
            new Task1("Tomas", 88)
        };

        // Sort students by name (A to Z) using lambda expression
        Arrays.sort(students, (s1, s2) ->
                s1.getName().compareTo(s2.getName()));

        // Print students sorted by name
        System.out.println("By name: " + Arrays.toString(students));

        // Sort students by grade (highest to lowest)
        Arrays.sort(students, (s1, s2) ->
                Integer.compare(s2.getGrade(), s1.getGrade()));

        // Print students sorted by grade
        System.out.println("By grade: " + Arrays.toString(students));
    }
}
