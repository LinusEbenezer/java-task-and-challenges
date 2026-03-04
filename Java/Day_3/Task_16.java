package MyCodingJourney.Java.Day_3;

public class Task_16 {
    public static int Sumuptotwenty() {
        int total_sum = 0;
        for (int i =1; i<=20; i++){
            total_sum +=i;
        }
        return total_sum;
    }
    public static int TotalEvenSum() {
        int total_sum = 0;
        for (int i =2; i<=20; i+=2){
            total_sum +=i;
        }
        return total_sum;
    }
    public static void main(String[] args) {
        int sum=Sumuptotwenty();
        int even_sum=TotalEvenSum();
        System.out.println("Even Sum: "+even_sum);
        System.out.println("Sum up to 20: "+sum);
    }
}

