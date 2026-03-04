package MyCodingJourney.Java.Day_3;

public class Task_17 {

    public static int countEvenNumbers(int n) {
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                count++;
            }
        }
        return count;
    }
   

    public static void main(String[] args) {
        int countNumber = countEvenNumbers(0);
        System.out.println("Count: " + countNumber);
        
      
    }
}