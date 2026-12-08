import java.util.Scanner;

public class ArrayList {

    private static final int MENU_EOF = -1;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            StudentManager manager = new StudentManager();
            runProgram(scanner, manager);
        }
    }

    private static void runProgram(Scanner scanner, StudentManager manager) {
        boolean running = true;

        while (running) {
            displayMenu();
            int choice = readMenuChoice(scanner);

            if (choice == MENU_EOF) {
                running = inputClosed();
            } else {
                running = handleChoice(choice, scanner, manager);
            }
        }

        System.out.println("Program terminated.");
    }

    private static void displayMenu() {
        System.out.println();
        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add student");
        System.out.println("2. Find student by ID");
        System.out.println("3. Update student grade");
        System.out.println("4. Remove student by ID");
        System.out.println("5. Display all students");
        System.out.println("6. Sort students by name");
        System.out.println("7. Sort students by grade");
        System.out.println("8. Exit");
        System.out.println("=====================================");
    }

    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            System.out.print("Enter choice (1-8): ");

            if (!scanner.hasNextLine()) {
                return MENU_EOF;
            }

            String line = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= 8) {
                    return choice;
                }
                System.out.println("Invalid choice. Please enter a number from 1 to 8.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter a number from 1 to 8.");
            }
        }
    }

    private static String readNonBlankString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);

            if (!scanner.hasNextLine()) {
                return null;
            }

            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be blank. Please try again.");
        }
    }

    private static Double readGrade(Scanner scanner) {
        while (true) {
            System.out.print("Enter grade: ");

            if (!scanner.hasNextLine()) {
                return null;
            }

            String line = scanner.nextLine().trim();

            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid grade format. Please enter a numeric value.");
            }
        }
    }

    private static boolean handleChoice(int choice, Scanner scanner, StudentManager manager) {
        switch (choice) {
            case 1: {
                System.out.println();
                System.out.println("--- Add Student ---");

                String id = readNonBlankString(scanner, "Enter student ID: ");
                if (id == null) {
                    return inputClosed();
                }

                String name = readNonBlankString(scanner, "Enter student name: ");
                if (name == null) {
                    return inputClosed();
                }

                Double grade = readGrade(scanner);
                if (grade == null) {
                    return inputClosed();
                }

                Student student = new Student(id, name, grade);

                if (manager.addStudent(student)) {
                    System.out.println("Student added successfully: " + student.toString());
                } else {
                    System.out.println("Student was not added. The ID may already exist, or the grade was not accepted.");
                }

                return true;
            }

            case 2: {
                System.out.println();
                System.out.println("--- Find Student by ID ---");

                String id = readNonBlankString(scanner, "Enter student ID: ");
                if (id == null) {
                    return inputClosed();
                }

                Student found = manager.findById(id);

                if (found == null) {
                    System.out.println("No student found with ID: " + id);
                } else {
                    System.out.println("Student found: " + found.toString());
                }

                return true;
            }

            case 3: {
                System.out.println();
                System.out.println("--- Update Student Grade ---");

                String id = readNonBlankString(scanner, "Enter student ID: ");
                if (id == null) {
                    return inputClosed();
                }

                Double grade = readGrade(scanner);
                if (grade == null) {
                    return inputClosed();
                }

                if (manager.updateGrade(id, grade)) {
                    System.out.println("Grade updated successfully for student ID: " + id);
                } else {
                    System.out.println("Student was not updated. No matching ID was found, or the grade was not accepted.");
                }

                return true;
            }

            case 4: {
                System.out.println();
                System.out.println("--- Remove Student by ID ---");

                String id = readNonBlankString(scanner, "Enter student ID: ");
                if (id == null) {
                    return inputClosed();
                }

                if (manager.removeById(id)) {
                    System.out.println("Student with ID " + id + " was removed successfully.");
                } else {
                    System.out.println("No student found with ID: " + id + ". Nothing was removed.");
                }

                return true;
            }

            case 5: {
                System.out.println();
                System.out.println("--- Display All Students ---");
                manager.displayAll();
                return true;
            }

            case 6: {
                System.out.println();
                System.out.println("--- Sort Students by Name ---");

                if (manager.isEmpty()) {
                    System.out.println("No students to sort.");
                } else {
                    manager.sortByName();
                    System.out.println("Students sorted by name:");
                    manager.displayAll();
                }

                return true;
            }

            case 7: {
                System.out.println();
                System.out.println("--- Sort Students by Grade ---");

                if (manager.isEmpty()) {
                    System.out.println("No students to sort.");
                } else {
                    manager.sortByGrade();
                    System.out.println("Students sorted by grade in ascending order:");
                    manager.displayAll();
                }

                return true;
            }

            case 8: {
                System.out.println("Exiting Student Management System. Goodbye.");
                return false;
            }

            default: {
                System.out.println("Invalid menu choice.");
                return true;
            }
        }
    }

    private static boolean inputClosed() {
        System.out.println("Input closed. Exiting program.");
        return false;
    }
}
