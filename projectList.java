import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Collections;
import java.util.Scanner;

class StudentManagement {
    static ArrayList<Integer> id = new ArrayList<>();
    static ArrayList<String> name = new ArrayList<>();
    static ArrayList<Integer> marks = new ArrayList<>();
    static LinkedList<String> attendance = new LinkedList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\nSTUDENT MANAGEMENT SYSTEM");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Remove Student");
            System.out.println("6. Add Attendance");
            System.out.println("7. Display Attendance");
            System.out.println("8. Remove Attendance");
            System.out.println("9. Student Statistics");
            System.out.println("10. Sort Student Names");
            System.out.println("11. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateMarks();
                    break;

                case 5:
                    removeStudent();
                    break;

                case 6:
                    addAttendance();
                    break;

                case 7:
                    displayAttendance();
                    break;

                case 8:
                    removeAttendance();
                    break;

                case 9:
                    statistics();
                    break;

                case 10:
                    sortNames();
                    break;

                case 11:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 11);
    }

    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter Marks: ");
        int studentMarks = sc.nextInt();

        if (studentMarks < 0 || studentMarks > 100) {
            System.out.println("Invalid Marks");
            return;
        }

        id.add(studentId);
        name.add(studentName);
        marks.add(studentMarks);

        System.out.println("Student Added Successfully");
    }

    static void displayStudents() {
        if (name.isEmpty()) {
            System.out.println("No Students Available");
            return;
        }

        System.out.println("ID\tName\tMarks");

        for (int i = 0; i < name.size(); i++) {
            System.out.println(id.get(i) + "\t" + name.get(i) + "\t" + marks.get(i));
        }

        System.out.println("Total Students: " + name.size());
    }

    static void searchStudent() {
        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        int index = name.indexOf(studentName);

        if (index != -1) {
            System.out.println("Student Found");
            System.out.println("ID: " + id.get(index));
            System.out.println("Name: " + name.get(index));
            System.out.println("Marks: " + marks.get(index));
        } else {
            System.out.println("Student Not Found");
        }
    }

    static void updateMarks() {
        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        int index = name.indexOf(studentName);

        if (index != -1) {
            System.out.print("Enter New Marks: ");
            int newMarks = sc.nextInt();

            if (newMarks >= 0 && newMarks <= 100) {
                marks.set(index, newMarks);
                System.out.println("Marks Updated Successfully");
            } else {
                System.out.println("Invalid Marks");
            }
        } else {
            System.out.println("Student Not Found");
        }
    }

    static void removeStudent() {
        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        int index = name.indexOf(studentName);

        if (index != -1) {
            id.remove(index);
            name.remove(index);
            marks.remove(index);

            System.out.println("Student Removed Successfully");
        } else {
            System.out.println("Student Not Found");
        }
    }

    static void addAttendance() {
        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        if (name.contains(studentName)) {
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            int choice = sc.nextInt();

            if (choice == 1) {
                attendance.addFirst(studentName);
            } else {
                attendance.addLast(studentName);
            }

            System.out.println("Attendance Added");
        } else {
            System.out.println("Student Not Found");
        }
    }

    static void displayAttendance() {
        if (attendance.isEmpty()) {
            System.out.println("No Attendance Available");
        } else {
            System.out.println("Present Students: " + attendance);
            System.out.println("Total Present: " + attendance.size());
        }
    }

    static void removeAttendance() {
        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        if (attendance.remove(studentName)) {
            System.out.println("Attendance Removed");
        } else {
            System.out.println("Student Not Found");
        }
    }

    static void statistics() {
        if (marks.isEmpty()) {
            System.out.println("No Student Records");
            return;
        }

        int highest = Collections.max(marks);
        int lowest = Collections.min(marks);

        int sum = 0;
        int count = 0;

        for (int m : marks) {
            sum = sum + m;

            if (m > 75) {
                count++;
            }
        }

        double average = (double) sum / marks.size();

        System.out.println("Total Students: " + marks.size());
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
        System.out.println("Average Marks: " + average);
        System.out.println("Students Above 75: " + count);
    }

    static void sortNames() {
        ArrayList<String> sorted = new ArrayList<>(name);

        Collections.sort(sorted);

        System.out.println("Ascending Order: " + sorted);

        Collections.reverse(sorted);

        System.out.println("Descending Order: " + sorted);
    }
}