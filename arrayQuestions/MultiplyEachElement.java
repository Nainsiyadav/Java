package arrayQuestions;

public class MultiplyEachElement {
    public static void main(String[] args) {
        int arr[] = {6,7,8,9,4,3};
        int size = arr.length;
        int newarr[] =new int[size];

        for (int i = 0; i < arr.length; i++) {
            newarr[i] = 10*arr[i];
        }
        for (int i = 0; i < newarr.length; i++) {
           System.out.println(newarr[i]);  
        }
       
    }
}
