public class BasicMath {
    //---------------------print all digits of number----------------------
    public static void printDigit(int num){
        while(num!=0){
            int digit = num%10;
            System.out.print(digit+" ");
            num = num/10;
        }
    }

    //---------------------count all digits of number-------------------
    public static void countDigits(int num){
        int count = 0;
        while(num !=0){
            int digit = num%10;
            count++;
            num = num/10;

        }
        System.out.println(count);
    }

    //-----------------------sum of all digits----------------------------
    public static void sumDigits(int num){
        int sum =0;
        while(num!=0){
        int digit = num%10;
        sum+= digit;
        num=num/10;        
       }
       System.out.println(sum);
    }
    //---------------------------------reverse all number of digit------------------------------------
    public static  int revDigit(int num){
        int revDigit = 0;
        while(num != 0){
            int digit = num%10;
            revDigit = revDigit*10 + digit;
            num = num/10;
        }
        return revDigit;
    }


    //--------------------------------palindrome number------------------------
    public static boolean isPalindrom(int num){
        int original = num;
        int reverse = revDigit(num);
        if(original == reverse){
            System.out.println("it is a palindrom number");
            return true;
        }else{
            System.out.println("it is not a palindrom number");
            return false;
        }
    }

    //------------------------prime number ----------------------------------

    public static boolean isPrimorNot(int num){
       
        for (int i = 2; i*i <= num; i++) {
           if(num%i==0){
            return false;
           } 
        }
        return true;
    }


    //-----------------------------GCD------------------------------------
    public static int getGCD(int a,int b){
        while(b != 0){
            int temp = b;
            b=a%b;
            a = temp;
        }
        int ans = a;
        return ans;
    }

    //---------------------------------LCM---------------------------
    // formula of  lcm= a*b/gcd , formula of gcd= (while(b !=0){ int temp =b; b = a%b; a=b;})
    public static int  getLCM(int a,int b){
        int gcd=getGCD(a, b);
        int product= a*b;
        int lcm= product/gcd;
        return  lcm;
    }

    //-------------------------------Armstrong number------------------------

    public static  boolean getArmstrong(int num){
        int sum =  0;
        int origiNum = num;
        while(num != 0){
            int digit = num%10;
            int cubeOfdigit= digit*digit*digit;
            sum += cubeOfdigit;
            num = num/10;
        }
        if(sum == origiNum){
            return true;
        }else{
            return false;
        }
    }

    //-----------------------------Perfect Number---------------------------

    public static boolean getPerfactNumber(int num){
        int sum = 1;
        for (int i = 2; i*i <= num; i++) {
          if(num%i==0) {
            int firstFactor  = i;
            int seconFactor = num/i;
            sum = sum+firstFactor+seconFactor;
          } 
        }
        if(sum==num){
            return true;
        }else{
            return false;
        }
    }

    //-----------------------------print all prime numbers----------------------------------
    public static  void printPrime(int n){
        for (int num = 2; num <= n; num++) {
            boolean isPrime = isPrimorNot(num);
            if(isPrime == true){
                System.out.println(num);
            }
        }
    }
    public static void main(String[] args) {
       int num = 7;
       printPrime(100);
       //System.out.print(getPerfactNumber(num));
       //System.out.print(getArmstrong(num));
       //System.out.print(getLCM(12, 18));
      
       //System.out.println(getGCD(18, 12));
       //System.out.print(isPrimorNot(num));
       //isPalindrom(num);
      // revDigit(num);
       //System.out.print(revDigit(num));
       //printDigit(num); 
       //countDigits(num);
       //sumDigits(num);
    }
}
