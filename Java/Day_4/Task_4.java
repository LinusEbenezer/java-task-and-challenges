package MyCodingJourney.Java.Day_4;

public class Task_4 {
    public static int sumArray(int[] arr){
        int totalSum=0;
        for(int i = 0; i< arr.length;i++){
            totalSum += arr[i];
        }
        return totalSum;
    }
    public static void main(String[] args) {
        int [] arr ={5,10,15,20,25};
        int sum= sumArray(arr);
        System.out.println("Sum Of Array: "+ sum );
    }
    
}