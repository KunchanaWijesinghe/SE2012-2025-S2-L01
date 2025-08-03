import java.util.Scanner;

public class Marks {
    static Scanner scanner = new Scanner(System.in);
    static int[][] studentMarks;
    static int n;
    static final int NUM_SUBJECTS = 3;

    public static void main(String[] args) {
        System.out.print("Enter your number of Students: ");
        n = scanner.nextInt();
        scanner.nextLine(); // Clear newline character
        studentMarks = new int[n + 1][NUM_SUBJECTS + 1]; // Index 1-3 for subjects

        while (true) {
            System.out.println("\nStudent Marks Management System");
            System.out.println("1. Add student marks: add [studentID]");
            System.out.println("2. Update student mark: update [studentID] [subjectID]");
            System.out.println("3. Get average for a subject: average_s [subjectID]");
            System.out.println("4. Get average for a student: average [studentID]");
            System.out.println("5. Get total mark of a student: total [studentID]");
            System.out.println("6. Display Grades Summary: grades");
            System.out.println("7. Exit");
            System.out.print("Enter command: ");

            String[] input = scanner.nextLine().trim().split("\\s+");
            String command = input[0].toLowerCase();

            try {
                switch (command) {
                    case "add":
                        if (input.length == 2) {
                            int studentID = Integer.parseInt(input[1]);
                            addStudentMarks(studentID);
                        } else {
                            System.out.println("Invalid format. Use: add [studentID]");
                        }
                        break;

                    case "update":
                        if (input.length == 3) {
                            int studentID = Integer.parseInt(input[1]);
                            int subjectID = Integer.parseInt(input[2]);
                            updateStudentMark(studentID, subjectID);
                        } else {
                            System.out.println("Invalid format. Use: update [studentID] [subjectID]");
                        }
                        break;

                    case "average_s":
                        if (input.length == 2) {
                            int subjectID = Integer.parseInt(input[1]);
                            getSubjectAverage(subjectID);
                        } else {
                            System.out.println("Invalid format. Use: average_s [subjectID]");
                        }
                        break;

                    case "average":
                        if (input.length == 2) {
                            int studentID = Integer.parseInt(input[1]);
                            getStudentAverage(studentID);
                        } else {
                            System.out.println("Invalid format. Use: average [studentID]");
                        }
                        break;

                    case "total":
                        if (input.length == 2) {
                            int studentID = Integer.parseInt(input[1]);
                            getStudentTotal(studentID);
                        } else {
                            System.out.println("Invalid format. Use: total [studentID]");
                        }
                        break;

                    case "grades":
                        displayGrades();
                        break;

                    case "exit":
                        System.out.println("Exiting program...");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid command. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. StudentID and SubjectID must be integers.");
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
    }

    private static void addStudentMarks(int studentID) {
        if (!validStudent(studentID)) return;

        if (studentMarks[studentID][1] != 0 || studentMarks[studentID][2] != 0 || studentMarks[studentID][3] != 0) {
            System.out.println("Student ID " + studentID + " already has marks.");
            return;
        }

        System.out.println("Enter marks for Student " + studentID + ":");

        for (int i = 1; i <= NUM_SUBJECTS; i++) {
            System.out.print(getSubjectName(i) + " (" + i + "): ");
            int mark = scanner.nextInt();
            if (mark < 0 || mark > 100) {
                System.out.println("Invalid mark. Please enter a value between 0 and 100.");
                i--; // Retry the same subject
                continue;
            }
            studentMarks[studentID][i] = mark;
        }
        scanner.nextLine(); // Clear buffer
    }

    private static void updateStudentMark(int studentID, int subjectID) {
        if (!validStudent(studentID)) return;
        if (subjectID < 1 || subjectID > NUM_SUBJECTS) {
            System.out.println("Invalid Subject ID. Use 1 (Math), 2 (Chem), 3 (Physics)");
            return;
        }

        System.out.print("Enter new mark for " + getSubjectName(subjectID) + ": ");
        int mark = scanner.nextInt();
        scanner.nextLine();

        if (mark < 0 || mark > 100) {
            System.out.println("Invalid mark. Please enter a value between 0 and 100.");
            return;
        }

        studentMarks[studentID][subjectID] = mark;
        System.out.println("Updated.");
    }

    private static void getSubjectAverage(int subjectID) {
        if (subjectID < 1 || subjectID > NUM_SUBJECTS) {
            System.out.println("Invalid subject ID.");
            return;
        }

        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += studentMarks[i][subjectID];
        }

        double average = (double) total / n;
        System.out.printf("Average marks for subject %s: %.2f\n", getSubjectName(subjectID), average);
    }

    private static void getStudentAverage(int studentID) {
        if (!validStudent(studentID)) return;

        int total = studentMarks[studentID][1] + studentMarks[studentID][2] + studentMarks[studentID][3];
        double avg = total / 3.0;
        System.out.printf("Average marks for student %d: %.2f\n", studentID, avg);
    }

    private static void getStudentTotal(int studentID) {
        if (!validStudent(studentID)) return;

        int total = studentMarks[studentID][1] + studentMarks[studentID][2] + studentMarks[studentID][3];
        System.out.println("Total marks for student " + studentID + ": " + total);
    }

    public static String getSubjectName(int id) {
        return switch (id) {
            case 1 -> "Mathematics";
            case 2 -> "Chemistry";
            case 3 -> "Physics";
            default -> "Unknown";
        };
    }

    public static boolean validStudent(int id) {
        if (id < 1 || id > n) {
            System.out.println("Invalid student ID.");
            return false;
        }
        return true;
    }

    public static void displayGrades() {
        System.out.println("\nGrades Summary:");
        System.out.println("--------------------------------------------------");
        System.out.printf("%-10s %-10s %-10s %-10s\n", "StudentID", "Math", "Chemistry", "Physics");
        System.out.println("--------------------------------------------------");

        for (int i = 1; i <= n; i++) {
            String mathGrade = getGrade(studentMarks[i][1]);
            String chemGrade = getGrade(studentMarks[i][2]);
            String physGrade = getGrade(studentMarks[i][3]);

            System.out.printf("%-10d %-10s %-10s %-10s\n", i, mathGrade, chemGrade, physGrade);
        }
        System.out.println("--------------------------------------------------");
    }

    public static String getGrade(int score) {
        if (score >= 90) return "Grade A";
        if (score >= 80) return "Grade B";
        if (score >= 70) return "Grade C";
        if (score >= 60) return "Grade D";
        return "Fail";
    }
}
