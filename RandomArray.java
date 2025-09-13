/*Write a program that generates five 4 digit random values and then finds their 
average value, and their minimum and maximum value. Use Math.random(), Math.min(),
 and Math.max().
  Hint => Write a method that generates array of 4 digit random numbers
  given the size as a parameter as shown in the method signature public int[] 
  generate4DigitRandomArray(int size) Write a method to find average, min and max value 
  of an array public double[] findAverageMinMax(int[] numbers) give the most easiest code 
  with easiest logic that fulfills requirement of this question' */

public class RandomArray {
    public int[] generate4DigitRandomArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = (int)(Math.random() * 9000) + 1000; 
        }
        return arr;
    }

    public double[] findAverageMinMax(int[] arr) {
        int sum = 0;
        int min = arr[0];
        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            min = Math.min(min, arr[i]);
            max = Math.max(max, arr[i]);
        }

        double avg = (double) sum / arr.length;
        return new double[]{avg, min, max};
    }

    public static void main(String[] args) {
        RandomArray obj = new RandomArray();

        int[] numbers = obj.generate4DigitRandomArray(5); 

        System.out.print("Random numbers: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        double[] stats = obj.findAverageMinMax(numbers);
        System.out.println("Average: " + stats[0]);
        System.out.println("Minimum: " + (int) stats[1]);
        System.out.println("Maximum: " + (int) stats[2]);
    }
}
