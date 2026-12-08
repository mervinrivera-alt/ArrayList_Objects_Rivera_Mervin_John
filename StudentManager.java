public class StudentManager {
    private final java.util.ArrayList<Student> students = new java.util.ArrayList<>();
    private static final double MIN_GRADE = 0.0;
    private static final double MAX_GRADE = 100.0;

    public boolean addStudent(Student s) {
        if (s == null) {
            return false;
        }

        String keyId = s.getId();
        String keyName = s.getName();
        double keyGrade = s.getGrade();

        if (keyId == null || keyId.trim().isEmpty()) {
            return false;
        }
        if (keyName == null || keyName.trim().isEmpty()) {
            return false;
        }
        if (!Double.isFinite(keyGrade) || keyGrade < MIN_GRADE || keyGrade > MAX_GRADE) {
            return false;
        }
        if (isDuplicateId(keyId)) {
            return false;
        }

        students.add(s);
        return true;
    }

    public Student findById(String id) {
        if (id == null) {
            return null;
        }

        String key = id.trim();
        if (key.isEmpty()) {
            return null;
        }

        for (Student s : students) {
            if (s.getId().equals(key)) {
                return s;
            }
        }

        return null;
    }

    public boolean updateGrade(String id, double grade) {
        if (!Double.isFinite(grade) || grade < MIN_GRADE || grade > MAX_GRADE) {
            return false;
        }

        Student s = findById(id);
        if (s == null) {
            return false;
        }

        s.setGrade(grade);
        return true;
    }

    public boolean removeById(String id) {
        Student s = findById(id);
        if (s == null) {
            return false;
        }

        students.remove(s);
        return true;
    }

    public void displayAll() {
        if (isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        System.out.println("Registered Students:");
        System.out.println("----------------------------------------");

        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).toString());
        }

        System.out.println("----------------------------------------");
        System.out.println("Total students: " + students.size());
    }

    public void sortByName() {
        if (students.size() < 2) {
            return;
        }

        students.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
    }

    public void sortByGrade() {
        if (students.size() < 2) {
            return;
        }

        students.sort((a, b) -> Double.compare(a.getGrade(), b.getGrade()));
    }

    public boolean isDuplicateId(String id) {
        return findById(id) != null;
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }
}
