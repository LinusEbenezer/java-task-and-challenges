package MyCodingJourney.Java.Day_4;

public class Task_5 {
    public static int findMin(int[] arr){
        int min=arr[0];
        for (int i=1; i<arr.length; i++){
            if (arr[i]<min) {
                min = arr[i];
            }  
        }
        return min;
    }
    public static void main(String[] args) {
        int[] arr={5,8,12,89,1,15};
        int min_Value=findMin(arr);
        System.out.println("Minimum value: "+ min_Value);
    }
}
