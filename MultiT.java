/*
class Process1 implements Runnable {

    public void run(){
        for(int i=0; i<=10; i++){
            System.out.println("Process1 : "+ i);
        }
    }
}
class Process2 implements Runnable {
 public   void run(){
        for(int i=0;i<=10;i++ ){
            System.out.println("Process2 : " + i);
        }
    }
}

public class MultiT {
    public static void main(String[] args){
      Process1 p1= new Process1();
      Process2 p2= new Process2();
      Thread t1= new Thread( p1);
      Thread t2= new Thread(p2);
      t1.start();
      t2.start();
    }
}
*/
// thread mein runable type ka variable hota toh wo 5 ya 5.6 ye sab nahi lega
// saath mein P1 and P2 ye bhi nahi kyuki ye Process type ka kyuki thread mein runable type ka variable accept hoga
// aur runable type ka object banta nhai toh wo  bolega ki tum mere child ka object bana lo
//then hum process1 aur process2 ko child banayenge runable ka
//through implements Runable


/*class Process1 extends Thread {

    public void run(){
        for(int i=0; i<=10; i++){
            System.out.println("Process1 : "+ i);
        }
    }
}
class Process2 extends Thread {
    public   void run(){
        for(int i=0;i<=10;i++ ){
            System.out.println("Process2 : " + i);
        }
    }
}

public class MultiT {
    public static void main(String[] args){
        Process1 t1= new Process1();
        Process2 t2= new Process2();
        t1.start();
        t2.start();
    }
}*/

// --------->Thread Synchronize<---------
import java.util.*;
class Account{
    int blnc;
    Account(int b){
        blnc = b;
    }
     boolean isSufficient_Blnc(int w){
        if(blnc>w){
            return true;
        }else{
            return false;
        }
    }
    void withdraw(int amt){
        blnc = blnc - amt;
        System.out.println("transaction succeddful. " );
        System.out.println("current Balanace is "+ blnc );
    }
}

class Customer implements Runnable{
    Account x1;
    Customer(Account j1, String s1){
        x1=j1;
    }
    public void run(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Amount to withdraw");
        int amt = sc.nextInt();
        if(x1.isSufficient_Blnc(amt)){
            x1.withdraw(amt);
        }else{
            System.out.println("inSufficient balance");
        }
    }

}

class MultiT{
  public static void main(String[] args){
Account  a1= new Account(5000);
Customer c1= new Customer(a1, "Amit");
Customer c2= new Customer(a1, "Sumit");
Thread t1= new Thread(c1);
Thread t2= new Thread(c2);
t1.start();
t2.start();

  }
}