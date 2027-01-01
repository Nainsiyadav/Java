package arrayQuestions;

public class FindMax {
    public static void main(String[] args) {
        int arr[] = {5,2,3,9,8,10,15};
        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println(max);
    }
}
