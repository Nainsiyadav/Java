package arrayQuestions;

public class FindUnSortedArray {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,1,7};

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>=arr[i+1]){
              System.out.println(i+1);//return index of unsorted element
              break;
            }
        }
    }
}
