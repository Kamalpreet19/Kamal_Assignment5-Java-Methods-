/*Create a program to find the bonus of 10 employees based on their years of service as well 
as the total bonus amount the 10-year-old company Zara has to pay as a bonus, along with the 
old and new salary.
Hint => 
Zara decides to give a bonus of 5% to employees whose year of service is more than 5 years or
 2% if less than 5 years
Create a Method to determine the Salary and years of service and return the same. Use the 
Math.random() method to determine the 5-digit salary for each employee and also use the
 random method to determine the years of service. Define 2D Array to save the salary and
  years of service.
Write a Method to calculate the new salary and bonus based on the logic defined above an
d return the new 2D Array of the latest salary and bonus amount 
Write a Method to Calculate the sum of the Old Salary, the Sum of the New Salary, and the
 Total Bonus Amount and display it in a Tabular Format
 */


public class BonusCalculator {
    public static int[][] generateEmployees(int n) {
        int[][] emp = new int[n][2]; 
        for (int i = 0; i < n; i++) {
            emp[i][0] = 10000 + (int)(Math.random() * 90000); 
            emp[i][1] = 1 + (int)(Math.random() * 10);       
        }
        return emp;
    }

    public static double[][] calculateBonus(int[][] emp) {
        int n = emp.length;
        double[][] result = new double[n][2];
        for (int i = 0; i < n; i++) {
            double bonus = (emp[i][1] > 5) ? emp[i][0] * 0.05 : emp[i][0] * 0.02;
            double newSalary = emp[i][0] + bonus;
            result[i][0] = newSalary;
            result[i][1] = bonus;
        }
        return result;
    }

    public static void displayTable(int[][] emp, double[][] result) {
        double totalOld = 0, totalNew = 0, totalBonus = 0;
        System.out.println("Emp#\tOld Salary\tYears\tBonus\tNew Salary");
        for (int i = 0; i < emp.length; i++) {
            totalOld += emp[i][0];
            totalBonus += result[i][1];
            totalNew += result[i][0];
            System.out.printf("%d\t%d\t\t%d\t%.2f\t%.2f\n", i+1, emp[i][0], emp[i][1], result[i][1], result[i][0]);
        }
        System.out.printf("Total\t%.2f\t\t\t%.2f\t%.2f\n", totalOld, totalBonus, totalNew);
    }

    public static void main(String[] args) {
        int n = 10;
        int[][] employees = generateEmployees(n);
        double[][] result = calculateBonus(employees);
        displayTable(employees, result);
    }
    
}
