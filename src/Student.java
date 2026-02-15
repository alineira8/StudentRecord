public class Student {
    private int id;
    private String name;
    private int age;
    private double score;

    public Student(int id, String name, int age, double score) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.score = score;
    }

    public int getId() {
        return id; }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public double getScore() { return score; }

    public void setScore(double score) { this.score = score; }

    @Override
    public String toString() {
        String scoreStr = (score == (long) score) ? String.valueOf((long) score) : String.valueOf(score);
        return id + " " + name + " " + age + " " + scoreStr;
    }

    public String toFileLine() {
        String scoreStr = (score == (long) score) ? String.valueOf((long) score) : String.valueOf(score);
        return id + "," + name + "," + age + "," + scoreStr;
    }
}