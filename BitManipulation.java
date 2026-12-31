public class BitManipulation {
    // find wether number is even or odd 
    public static void getEven(int n){
        int bitMask = 1;
        if((n&bitMask) == 0){
            System.out.println("number is even ");
        }else{
            System.out.println("number is odd ");
        }
    }
  //  find ith bit 
  public static int getBit(int n , int i){
    int bitMask = 1<<i;
    if((n&bitMask)==0){
        return 0;
    }else{
        return 1;
    }
  }
  public static int setithBit(int n, int i){
    int bitMask = 1<<i;
    return n | bitMask;
  }
  // clear ith bit 
  public static int clearIthBit(int n , int i){
    int bitMask = ~(1<<i);
    return n & bitMask;
  }
  public static int updateIthit(int n, int i, int newBit){
    if(newBit == 0){
      return clearIthBit(n, i);
    }else{
      return setithBit(n, i);
    }
  }
  public static int clearLastbit(int  n, int i){
    int bitMask = (~0)<<i;
    return n & bitMask;
  }
  public  static int clearBitinRange(int n , int i,int j){
    int a = (~0)<<(j+1);
    int b = (1<<i)-1;
    int bitMask = a|b;
    return n & bitMask;

  }
  public static boolean ispower(int n){
   return (n&(n-1))==0;
  }
  public static int countsetbit(int n){
    int count = 0;
    while(n>0){
      if((n&1) == 0){
        count++;
      }
      n = n>>1;
    }
    return count;
  }
    public static void main(String[] args) {
        
    /*System.out.println(5&4);
    System.out.println(5|4);
    System.out.println(5^2);
    System.out.println(~5);
    System.out.println(5<<2);
    System.out.println(5>>2);*/
    //getEven(4);
    //System.out.println(getBit(10, 3));
    //System.out.println(setithBit(10, 3));
    //System.out.println(clearIthBit(10, 3));
    //System.out.println(updateIthit(10, 2, 1));
    //System.out.println(updateIthit(10, 2, 0));
    //System.out.println(clearLastbit(15,2));
    // System.out.println(clearBitinRange(10,2,4));
    // System.out.println(ispower(15));
    //System.out.println(countsetbit(10));
     // System.out.println( 5>>1);

  // ----------------Printing table of 2 using bitwise operator----------------------
    //  for (int i = 1; i < 11; i++) {
    //   System.out.println("2x"+ i + " = " +(i<<1));
    //  }

     //------------------swap two numbers using xor-----------------
      /*int a = 5; int b=6;
      System.out.println("befor swap a " + a);
      System.out.println("Befoe swap b " +b);

      a= a^b;
      b=a^b;  // a=a^b = b=(put value of a)^b , b= a^b^b , b= a,b=5
      a=a^b;  // a= a^(put value of b), a= a^a^b, a= b, a= 6
      System.out.println("after swap a " + a);  // a=6
      System.out.println("after swap b " + b);  // b=5*/

      //------------------------find unique number (when all numbers accure twice)----------
      //  int arr[] = {2,3,4,5,6,2,3,4,5};
      //  int result = 0;
      //  for (int i = 0; i < arr.length; i++){
      //    result = result^arr[i];
      //  }
      //  System.out.println(result);


      // ---------finding set bit ( ) -----------------------------
      /*int n =5; int count = 0;
      
      while(n!=0){
        if((n&1) ==1){
          count++ ;
        }
        n = n>>1; // (to remove the last bit )
      }
      
      System.out.println(" count is "+ count);  */

      //Remove last set bit of a number (Set Bit means a bit whose value is 1 in the binary representation of a number)------------
      // int a =2;
      // a =  a&(a-1);
      // System.out.println(a);

      //--------------------------find missing value in array(using xor)--------------------------
      int arr[] = {1,2,3,5};
      int xor1 = 0;
      int xor2 = 0;
      for (int i = 0; i < 5; i++) {
        xor1 =  xor1^(i+1);
      }
      for (int i = 0; i < arr.length; i++) {
        xor2 = xor2^arr[i]; 
      }
      int missing = xor1^xor2;
      System.out.println(missing);
      
    }
}