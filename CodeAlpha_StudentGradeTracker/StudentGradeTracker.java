import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> grades = new ArrayList<>();

        System.out.println("===== Student Grade Tracker =====");

        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        while (n <= 0) {
            System.out.print("Please enter a valid number of students: ");
            n = sc.nextInt();
            sc.nextLine();
        }

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            int grade;

            while (true) {

                System.out.print("Enter grade (0-100): ");
                grade = sc.nextInt();
                sc.nextLine();

                if (grade >= 0 && grade <= 100) {
                    break;
                }

                System.out.println("Invalid grade! Please enter marks between 0 and 100.");
            }

            names.add(name);
            grades.add(grade);
        }

        int sum = 0;
        int highest = grades.get(0);
        int lowest = grades.get(0);

        for (int grade : grades) {

            sum += grade;

            if (grade > highest) {
                highest = grade;
            }

            if (grade < lowest) {
                lowest = grade;
            }
        }

        double average = (double) sum / grades.size();

        System.out.println("\nStudent Grade Report");
        System.out.println();

        for (int i = 0; i < names.size(); i++) {

            int grade = grades.get(i);
            String gradeLetter;

            if (grade >= 90) {
                gradeLetter = "A+";
            } else if (grade >= 80) {
                gradeLetter = "A";
            } else if (grade >= 70) {
                gradeLetter = "B";
            } else if (grade >= 60) {
                gradeLetter = "C";
            } else if (grade >= 50) {
                gradeLetter = "D";
            } else {
                gradeLetter = "F";
            }

            System.out.println(
                    names.get(i) + " : " +
                    grade + " (" + gradeLetter + ")");
        }

        System.out.printf("\nAverage Score : %.2f%n", average);
        System.out.println("Highest Score : " + highest);
        System.out.println("Lowest Score  : " + lowest);

        sc.close();
    }
}