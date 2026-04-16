

public class App {
    public static void main(String[] args) {
        StudentService service = new StudentService();

        service.addStudent(new Student(1, "Divyansh"));
        service.addStudent(new Student(2, "Ridhima"));

        System.out.println("Student List:");
        service.displayStudents();
    }
}

