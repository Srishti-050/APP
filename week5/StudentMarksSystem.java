// Student class
class Student {
    private String name;
    private int marks; // Encapsulated field

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    // Public getter: students can view marks
    public int getMarks() {
        return marks;
    }

    // Private setter: only accessible within package or via Teacher
    private void setMarks(int marks) {
        this.marks = marks;
    }

    // Method accessible to teacher to update marks
    public void updateMarksByTeacher(int marks, Teacher teacher) {
        if (teacher != null) {
            setMarks(marks);
            System.out.println("Marks updated by teacher.");
        } else {
            System.out.println("Only teachers can update marks!");
        }
    }

    public String getName() {
        return name;
    }
}

// Teacher class
class Teacher {
    private String name;

    public Teacher(String name) {
        this.name = name;
    }

    public void assignMarks(Student student, int marks) {
        student.updateMarksByTeacher(marks, this);
    }
}

// Main class
public class StudentMarksSystem {
    public static void main(String[] args) {
        Student s1 = new Student("Srishti", 85);
        Teacher t1 = new Teacher("Mr. Sharma");

        System.out.println(s1.getName() + "'s marks: " + s1.getMarks());

        // Teacher updating marks
        t1.assignMarks(s1, 95);

        System.out.println(s1.getName() + "'s marks after update: " + s1.getMarks());

        // Student trying to update marks (not allowed)
        s1.updateMarksByTeacher(100, null); // Only teacher can update
    }
}
