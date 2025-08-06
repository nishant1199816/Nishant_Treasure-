/*import java.util.*;
class Array{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        System.out.println("enter the size of the array");
        int size= sc.nextInt();

        int[] number= new int[size];
        System.out.println("enter " + size+ " Number");

        for(int i=0; i<size;i++){
            number[i]= sc.nextInt();
        }

        System.out.println("you entered these number");
        for(int i=0; i<size; i++){
            System.out.println(number[i]);
        }
    }
}
*/
//Take an array as input from the user. Search for a
//given number x and print the index at which it occurs.
import java.util.*;
public class Array{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

           //Taking input for array size
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();
        int[] arr= new  int[size];

        //Taking input for array element
        System.out.println("Enter "+ size +" numbers");
        for(int i=0; i<size; i++) arr[i]=sc.nextInt();

        //printing the array elements
        System.out.println("Array element");
        for(int i=0; i<arr.length; i++) System.out.print(arr[i] + " ");
        System.out.println();

        //seaching for a element in the array
        System.out.println("enter the element to find its index");
        int x= sc.nextInt();

        boolean found = false;

        for(int i=0; i<size; i++){
            if(arr[i]==x) {
                System.out.println("index of the number is : "+i);
                found= true;
                break;
            }
        }sc.close();


    }
}



// how to find median of array
/*
import java.util.*;
public class Practice{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the size of array");
        int size= sc.nextInt();

        System.out.println("enter the array");
        int[] arr= new int[size];
        for(int i=0; i<size;i++) {
            System.out.println(arr[i]=sc.nextInt());
        }

        System.out.println(" sorted Array element");

        for(int i=0; i<arr.length-1; i++){
            for(int j=0; j<arr.length-1-i; j++){
                if(arr[j]>arr[j+1]){
                    int temp= arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }

for(int i=0; i< arr.length; i++) {
    System.out.print(arr[i]+ " ");
}
        //find the median
        System.out.println( );
        double median;
        int n= arr.length;
        if(n%2==1){
            median= arr[n/2];
        }else{
            median= (arr[n/2 -1]+ arr[n/2])/2.0;
        }
        System.out.println("medain : " + median);


    }
}*/
// fing median of two array
/*import java.util.Arrays;

class Pract{
    public void medianArr(int[] num1, int[] num2){
        int[] merge = new int[num1.length + num2.length];

        for(int i=0; i<num1.length; i++){
           merge[i]= num1[i];
        }
        for(int i=0; i<num2.length; i++){
            merge[num1.length +i]= num2[i];
        }

        Arrays.sort(merge);

        int n= merge.length;
        double median;

        if(n%2==1){
            median= merge[n/2];
        }else{
            median= (merge[n/2-1]+ merge[n/2])/2.0;
        }
        System.out.println("Median: " + median);
    }


    public static void main(String[] args){
        int[] num1 = {1,3};
        int[] num2= {2};
        Pract ans= new Pract();
        ans.medianArr(num1, num2);
    }
}*/