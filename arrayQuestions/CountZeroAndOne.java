package arrayQuestions;

public class CountZeroAndOne {
   public static void main(String[] args) {
    int arr[] = {1,0,0,1,0,1,1,0};
    int countZero = 0;
    int countOne =0;

    for (int i = 0; i < arr.length; i++) {
        if(arr[i]==1){
            countOne++;
        }
        else{
            countZero++;
        }
    }
    System.out.println("count 1 "+ countOne + "count 0 "+countZero);
   } 
}
