package arrayQuestions;

public class SumOfPositiveAndNegative {
   public static void main(String[] args) {
    int arr[] = {1,5,3,-2,4,-9,-3,1};
    int PosSum = 0;
    int NegSum = 0;

    for (int i = 0; i < arr.length; i++) {
        if(arr[i]>0){
            PosSum = PosSum+arr[i];
        }
        else{
            NegSum = NegSum+arr[i];
        }
    }
    System.out.println("Positive Sum is " + PosSum + " and Negative sum is "+ NegSum);

   } 
}
