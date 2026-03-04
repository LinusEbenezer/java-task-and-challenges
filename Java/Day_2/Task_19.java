package MyCodingJourney.Java.Day_2;
/*Write a program that calculates:

Sum of numbers from 1 to 20.*/

public class Task_19 {
    public static void main(String[] args) {
        int total_sum = 0;
        for (int i =1; i<=20; i++){
            total_sum +=i;
        }
        System.out.println("Total Sum: "+ total_sum);
    }
}
