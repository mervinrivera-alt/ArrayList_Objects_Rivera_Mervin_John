public class Student {
    private static final double MIN_GRADE = 0.0;
    private static final double MAX_GRADE = 100.0;

    private String id;
    private String name;
    private double grade;

    public Student(String id, String name, double grade) {
        this.id = (id == null) ? "" : id.trim();
        this.name = (name == null) ? "" : name.trim();
        this.grade = grade;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        if (!Double.isFinite(grade) || grade < MIN_GRADE || grade > MAX_GRADE) {
            throw new IllegalArgumentException("Grade must be finite and between 0.0 and 100.0");
        }
        this.grade = grade;
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Grade: %.2f", id, name, grade);
    }
}
