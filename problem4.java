class Student {

    private int id;
    private String name;
    private int marks;

    public Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public boolean isPassed() {
        return marks >= 40;
    }
}


public class problem4 {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Sathwik", 78);
        Student s2 = new Student(102, "Ravi", 35);

        displayResult(s1);
        displayResult(s2);
    }

    static void displayResult(Student s) {
        System.out.println("ID: " + s.getId());
        System.out.println("Name: " + s.getName());
        System.out.println("Marks: " + s.getMarks());

        if (s.isPassed()) {
            System.out.println("Res: Passed");
        } else {
            System.out.println("Res: Failed");
        }

        System.out.println("   ");
    }
}
