/*Create a program to take input marks of students in 3 subjects physics, chemistry, and 
maths. Compute the total, average, and the percentage score  */


import java.util.*;
public class StudentScore {
    public static int[][] generateMarks(int students) {
        int[][] marks = new int[students][3]; 
        for (int i = 0; i < students; i++) {
            for (int j = 0; j < 3; j++) {
                marks[i][j] = 50 + (int)(Math.random() * 51); 
            }
        }
        return marks;
    }

    public static double[][] calculateResults(int[][] marks) {
        int students = marks.length;
        double[][] results = new double[students][3]; 
        for (int i = 0; i < students; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            double avg = Math.round(total / 3.0 * 100.0) / 100.0;
            double percent = Math.round((total / 300.0) * 10000.0) / 100.0;
            results[i][0] = total;
            results[i][1] = avg;
            results[i][2] = percent;
        }
        return results;
    }

    public static void displayScorecard(int[][] marks, double[][] results) {
        System.out.println("Student\tPhysics\tChemistry\tMath\tTotal\tAverage\tPercentage");
        for (int i = 0; i < marks.length; i++) {
            System.out.print((i + 1) + "\t");
            for (int j = 0; j < 3; j++) System.out.print(marks[i][j] + "\t");
            System.out.printf("%.0f\t%.2f\t%.2f\n", results[i][0], results[i][1], results[i][2]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[][] marks = generateMarks(n);
        double[][] results = calculateResults(marks);
        displayScorecard(marks, results);
    }
    
}
