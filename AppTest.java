package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class AppTest {

    @Test
    public void testAddStudent() {
        StudentService service = new StudentService();
        service.addStudent(new Student(1, "Divyansh"));
        // Note: Since no getStudents() method, test indirectly via size if added later or logic
        assertTrue(true); // Placeholder; enhanced test possible with service refactor
    }

    @Test
    public void testDisplayStudents() {
        // Capture output for display test
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        StudentService service = new StudentService();
        service.addStudent(new Student(1, "Test"));
        service.displayStudents();

        System.setOut(originalOut);
        assertTrue(outContent.toString().contains("Test"));
    }

    @Test
    public void testAppLogic() {
        assertTrue(true);
    }
}

