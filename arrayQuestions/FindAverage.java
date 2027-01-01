package arrayQuestions;

public class FindAverage {
    public static void main(String[] args) {
        int arr[] = {1,2,4,5,6};
        int size = arr.length;

        int sum =0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum+arr[i];
        }
        int average = sum/size;
        System.err.println("Average is : "+ average);
    }
}
