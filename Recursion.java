// print number from 5 to 1
/*public class Recursion{
    public static void printNumber(int n){
        if(n==0) return;
        System.out.println(n);
        printNumber(n-1);
    }
    public static void main(String[] args){
        int n=5;
        printNumber(n);
    }
}*/
// number 1 to 5
/*class Recursion{
    public static void printNumber(int n){
        if(n==6) return;
        System.out.println(n);
        printNumber(n+1);
    }
    public static void main(String[] args){
        int n=1;
        printNumber(n);
    }
}*/
// without recursion
/*class Practice{
    public static void main(String[] args){
        int n=6;
        for (int i = 1; i < n; i++) {
            System.out.print(i+" ");
        }
    }
}*/
// print sum of n
/*class Recursion{
    public static void printSum(int i,int n, int sum){
        if(i==n){
            sum+=i;
            System.out.println(sum);
            return;
        }
        sum+= i;
        printSum(i+1, n, sum);
    }
    public static void main(String[] args){
printSum(1,5,0);
    }
}*/
// print sum of n
/*class Practice{
    public static int sumOfNumber(int n){
        if(n==1) return 1 ;
        return n+ sumOfNumber(n-1);
    }
    public static void main(String[] args){
        int n=5;
        int result=sumOfNumber(n);
        System.out.println("sum of no. from 1 to "+n+ " is "+ result);
    }
}*/
// calculate Factorial
/*class Recursion{
    public static int Factorial(int n){
        if(n==1 || n==0){
            return 1;
        }
        int fact_nm1=Factorial(n-1);
        int fact= n*fact_nm1;
        return fact;
    }
    public static void main(String[] args){
        int n=10;
        int output= Factorial(n);
        System.out.println("factorial of number "+ "'"+ n +"'"+" : "+ output);
//        int output =Factorial(5);
//        System.out.println(" factorial of number '5' : "+ output);
    }
}
*/

// print fabonacci series
/*class Recursion{
    public static void printFab(int a, int b, int n){
       if(n==0)return;
        int c= a+b;
        System.out.println(c);
        printFab(b,c,n-1);
    }

    public static void main(String[] args){
        int a=0,b=1;
        System.out.println(a);
        System.out.println(b);
        int n= 7;
       printFab(a,b,n-2);

    }
}*/
// Print x^n (Stack height=n)
/*class Recursion{
    public static int printNumber(int x , int n){
        if(n==0) return 1;
        if(x==0)return 0;
        int x_nm1= printNumber(x, n-1);
        int xPowerN= x*x_nm1;
        return xPowerN;

    }
    public static void main(String[] args){
        int x=2, n=3;
        int output=printNumber(x,n);
        System.out.println(output);
    }
}*/
// without recursion
/*class Recursion{
    public static int power(int x, int n){
        int result= 1;
        for(int i=0; i<n; i++){
            result *= x;
        }return result;
    }
    public static void main(String[] args){
        int x=2, n=5;
        int output= power(x,n);
        System.out.println(output);
    }
}*/
// Tower of hanoi
/*class Recursion{
         static int count=0;
    public static void towerOfHanoi(int n, String source, String helper, String des){
        if(n==1){
            count++;
            System.out.println("step "+ count+" : transfer "+ n + "from "+ source +" to "+ des );
            return;
        }
        if (n == 0) {
            System.out.println("Tower is empty");
            return;
        }
        towerOfHanoi(n-1, source,des,helper);
        count++;
        System.out.println("step "+ count+" : transfer "+ n + "from "+ source +" to "+ des );
        towerOfHanoi(n-1, helper, source, des);
    }
    public static void main(String[] args){
        int n=10;
        towerOfHanoi(n, "S", "H", "D");
        System.out.println("Total step : " + count);
    }
}*/
//class Practice {
//    static int count = 0;
//
//    public static void towerOfHanoi(int n, String source, String helper, String destination) {
//        if (n == 0) {
//            return; // No disk to move
//        }
//
//        // Step 1: Move n-1 disks from source to helper
//        towerOfHanoi(n - 1, source, destination, helper);
//
//        // Step 2: Move 1 disk from source to destination
//        count++;
//        System.out.println("Step " + count + ": transfer disk " + n + " from " + source + " to " + destination);
//
//        // Step 3: Move n-1 disks from helper to destination
//        towerOfHanoi(n - 1, helper, source, destination);
//    }
//
//    public static void main(String[] args) {
//        int n = 3;
//        towerOfHanoi(n, "S", "H", "D");
//        System.out.println("Total steps: " + count);
//    }
//}
