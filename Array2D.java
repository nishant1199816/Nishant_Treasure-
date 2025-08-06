import java.util.*;
public class Array2D{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        System.out.println("enter the size of row :");
        int row= sc.nextInt();
        System.out.println("enter the size of cols :");
        int cols= sc.nextInt();


        int [][] number=new int [row][cols];
        System.out.println("enter (" +row+"x"+cols +") number");

        for(int i=0; i<row; i++){
            for (int j=0; j<cols;j++){
                number[i][j]= sc.nextInt();
            }
        }
        System.out.println("enter the number to find location ");
        int x= sc.nextInt();

        for (int i=0;i<row; i++){
            for(int j=0; j<cols; j++){
                if(number[i][j]==x){
                    System.out.println("number found at location (" +i+","+j+")");
                }
            }
        }
    }
}

