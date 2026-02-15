import java.io.*;
import java.util.*;

public class StudentManager {
    private final String fileName;

    private final ArrayList<Student> students = new ArrayList<>();

    public StudentManager(String fileName) {
        this.fileName = fileName;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void loadFromFile() {
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("File not found: " + fileName);
            System.out.println("Creating new empty file...");
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("Error creating file: " + e.getMessage());
            }
            System.out.println("Loaded 0 students from the file.");
            return;
        }

        int loaded = 0;
        int skipped = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean empty = true;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                empty = false;

                String[] parts = line.split(",");
                if (parts.length != 4) {
                    skipped++;
                    continue;
                }

                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    int age = Integer.parseInt(parts[2].trim());
                    double score = Double.parseDouble(parts[3].trim());

                    if (id <= 0 || name.isEmpty() || age < 0 || score < 0 || score > 100) {
                        skipped++;
                        continue;
                    }

                    if (findById(id) != null) {
                        skipped++;
                        continue;
                    }

                    students.add(new Student(id, name, age, score));
                    loaded++;
                } catch (NumberFormatException e) {
                    skipped++;
                }
            }

            if (empty) System.out.println("The file is empty.");
            System.out.println("Loaded " + loaded + " students from the file.");
            if (skipped > 0) System.out.println("Skipped " + skipped + " invalid record(s).");

        } catch (IOException e) {
            System.out.println("File read error: " + e.getMessage());
        }
    }

    public void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Student s : students) {
                bw.write(s.toFileLine());
                bw.newLine();
            }
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("File write error: " + e.getMessage());
        }
    }

    public void displayAll() {
        System.out.println("--- Student List ---");
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public Student getTopStudent() {
        if (students.isEmpty()) return null;
        Student top = students.get(0);
        for (Student s : students) {
            if (s.getScore() > top.getScore()) top = s;
        }
        return top;
    }

    public Student getLowestStudent() {
        if (students.isEmpty()) return null;
        Student low = students.get(0);
        for (Student s : students) {
            if (s.getScore() < low.getScore()) low = s;
        }
        return low;
    }

    public double getAverageScore() {
        if (students.isEmpty()) return 0;
        double sum = 0;
        for (Student s : students) sum += s.getScore();
        return sum / students.size();
    }

    public void displayPassed() {
        System.out.println("Students who passed:");
        boolean found = false;
        for (Student s : students) {
            if (s.getScore() >= 60) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) System.out.println("None");
    }

    public void displayFailed() {
        System.out.println("Students who failed:");
        boolean found = false;
        for (Student s : students) {
            if (s.getScore() < 60) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) System.out.println("None");
    }

    public void addStudent(Student s) {
        if (findById(s.getId()) != null) {
            System.out.println("Error: Student ID already exists.");
            return;
        }
        students.add(s);
        System.out.println("Student added successfully.");
    }

    public void updateScore(int id, double newScore) {
        Student s = findById(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        s.setScore(newScore);
        System.out.println("Score updated successfully.");
    }

    public Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    public void sortByScoreDesc() {
        students.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));
        System.out.println("Students sorted by score (highest to lowest).");
    }

    public void exportFailed(String failedFile) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(failedFile))) {
            int count = 0;
            for (Student s : students) {
                if (s.getScore() < 60) {
                    bw.write(s.toFileLine());
                    bw.newLine();
                    count++;
                }
            }
            System.out.println("Exported " + count + " failed student(s) to " + failedFile);
        } catch (IOException e) {
            System.out.println("Export error: " + e.getMessage());
        }
    }
}