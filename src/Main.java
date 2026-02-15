import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager("students.txt");
        manager.loadFromFile();

        while (true) {
            System.out.println("\nStudent Record Management");
            System.out.println("1. Display all students");
            System.out.println("2. Show stats (avg, top, lowest)");
            System.out.println("3. Show passed students");
            System.out.println("4. Show failed students");
            System.out.println("5. Add new student");
            System.out.println("6. Update student score");
            System.out.println("7. Sort by score (bonus)");
            System.out.println("8. Export failed students (bonus)");
            System.out.println("9. Save to file");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);

            if (choice == 0) {
                manager.saveToFile();
                System.out.println("Goodbye!");
                break;
            }

            switch (choice) {
                case 1 -> manager.displayAll();

                case 2 -> {
                    if (manager.getStudents().isEmpty()) {
                        System.out.println("No students to analyze.");
                        break;
                    }
                    double avg = manager.getAverageScore();
                    System.out.printf("Average score: %.2f%n", avg);

                    var top = manager.getTopStudent();
                    var low = manager.getLowestStudent();

                    System.out.println("Top student: " + top.getName() + " (" + (int)top.getScore() + ")");
                    System.out.println("Lowest student: " + low.getName() + " (" + (int)low.getScore() + ")");
                }

                case 3 -> manager.displayPassed();
                case 4 -> manager.displayFailed();

                case 5 -> {
                    System.out.print("Enter ID: ");
                    int id = readInt(sc);

                    System.out.print("Enter name: ");
                    String name = sc.nextLine().trim();

                    System.out.print("Enter age: ");
                    int age = readInt(sc);

                    System.out.print("Enter score (0-100): ");
                    double score = readDouble(sc);

                    if (id <= 0 || name.isEmpty() || age < 0 || score < 0 || score > 100) {
                        System.out.println("Invalid input. Student not added.");
                    } else {
                        manager.addStudent(new Student(id, name, age, score));
                    }
                }

                case 6 -> {
                    System.out.print("Enter student ID to update: ");
                    int id = readInt(sc);

                    System.out.print("Enter new score (0-100): ");
                    double score = readDouble(sc);

                    if (score < 0 || score > 100) {
                        System.out.println("Invalid score.");
                    } else {
                        manager.updateScore(id, score);
                    }
                }

                case 7 -> manager.sortByScoreDesc();
                case 8 -> manager.exportFailed("failed_students.txt");
                case 9 -> manager.saveToFile();

                default -> System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }

    static int readInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }

    static double readDouble(Scanner sc) {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }
}