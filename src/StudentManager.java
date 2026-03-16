import java.io.*;
import java.util.*;

public class StudentManager {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        String fileName = "students.txt";

        // Reading students from file
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                int age = Integer.parseInt(parts[2].trim());
                double score = Double.parseDouble(parts[3].trim());

                students.add(new Student(id, name, age, score));
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // Check if list is empty
        if (students.isEmpty()) {
            System.out.println("No students found in the file.");
        }

        // Display all students
        System.out.println("All Students:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Calculate highest, lowest, and average score
        if (!students.isEmpty()) {

            Student highest = students.get(0);
            Student lowest = students.get(0);
            double total = 0;

            for (Student s : students) {
                total += s.getScore();

                if (s.getScore() > highest.getScore()) {
                    highest = s;
                }

                if (s.getScore() < lowest.getScore()) {
                    lowest = s;
                }
            }

            double average = total / students.size();

            System.out.println("\nHighest Score: " + highest);
            System.out.println("Lowest Score: " + lowest);
            System.out.println("Average Score: " + average);
        }

        // Passed students
        System.out.println("\nPassed Students:");
        for (Student s : students) {
            if (s.getScore() >= 60) {
                System.out.println(s);
            }
        }

        // Failed students
        System.out.println("\nFailed Students:");
        for (Student s : students) {
            if (s.getScore() < 60) {
                System.out.println(s);
            }
        }

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n1. Add Student");
        System.out.println("2. Update Student Score");
        System.out.print("Choose option: ");
        int choice = scanner.nextInt();

        if (choice == 1) {

            System.out.print("Enter ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Age: ");
            int age = scanner.nextInt();

            System.out.print("Enter Score: ");
            double score = scanner.nextDouble();

            students.add(new Student(id, name, age, score));

            System.out.println("Student added successfully.");

        } else if (choice == 2) {

            System.out.print("Enter Student ID to update: ");
            int id = scanner.nextInt();

            boolean found = false;

            for (Student s : students) {
                if (s.getStudentId() == id) {

                    System.out.print("Enter new score: ");
                    double newScore = scanner.nextDouble();
                    s.setScore(newScore);

                    System.out.println("Score updated.");
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Student not found.");
            }
        }

        // Save students back to file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {

            for (Student s : students) {
                bw.write(s.getStudentId() + "," +
                        s.getName() + "," +
                        s.getAge() + "," +
                        s.getScore());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        System.out.println("Data saved successfully.");
    }
}