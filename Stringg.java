/*
import java.util.*;
public class Stringg {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name= sc.nextLine();

        System.out.println("your name is " + name);
        for (int i=0; i<name.length(); i++){
            System.out.println(name.charAt(i));
        }
    }
}
*/

/*import java.util.*;
class Stringg{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println(" enter a string ");
        String n= sc.nextLine();


        System.out.println("character in the string are :");
        for(int i=0; i<n.length();i++){
            System.out.println(n.charAt(i));
        }
        System.out.println("Enter the character you want to find:");
        char x= sc.next().charAt(0);
        for(int i=0; i<n.length();i++){
            if(n.charAt(i)==x){
                System.out.println("chararcter found at index : "+i);

            }
        }
    }
}*/


//-------->StringBuilder<--------
/*class Stringg{
    public static void main(String [] args){
        StringBuilder sd= new StringBuilder("Tony");
        System.out.println(sd.charAt(0));
        sd.setCharAt(0,'S');
        System.out.println(sd);
    }
}*/


//1️⃣String do tarike se ban sakti hai:
/*class Stringg{
    public static void main(String[] args){
        String s1= "hello";
        String s2= new String("hello");
        System.out.println(s1);
        System.out.println(s2);
    }
}*/

//2️⃣ String ki Length nikalna
/*class Stringgg{
    public static void main(String[] args){
        String s1= "hello world!!";
        System.out.println(" length: " +s1.length());
    }
}
*/
//3️⃣ String Concatenation (Do Strings ko jodna)
/*class Stringgg{
    public static void main(String[] args){
        String s1= "My name is ";
        String s2= "nishant";

        System.out.println(s1.concat(s2));
        System.out.println("Second way:" + s1 + s2);
    }
}*/

//4️⃣ Character Extraction (charAt(), substring())
/*class Stringg{
    public static void main(String[] args ){
        String str= "hello world!!!!@@##";
        System.out.println(str.charAt(1));
        System.out.println(str.substring(2,10));
    }
}*/

//5️⃣ String Comparison (equals(), compareTo())
/*class Stringg{
    public static void main(String[] args ){
        String str1= "Java";
        String str2= "java";

        System.out.println(str1.equals(str2));  // case-sensitive
        System.out.println(str1.equalsIgnoreCase(str2)); // ignore case
        System.out.println(str1.compareTo(str2));
    }
}
*/
//6️⃣ Searching in String (indexOf(), lastIndexOf())
/*class Stringg{
    public static void main(String[] args ){
        String str= "hello oworld";
        int firstIndex= str.indexOf('o');
        System.out.println("first 'o' index: "+ firstIndex);

        int secondIndex= str.indexOf('o' , firstIndex+1);
        System.out.println("second 'o' index: "+ secondIndex);

        System.out.println(str.lastIndexOf('o'));
    }
}*/

// 7️⃣ Agar Multiple 'o' Ho Toh Loop Use Karein

class Stringg{
    public static void main(String[] args ){
    String str= "oHello oworld";
    int index= str.indexOf('o');

    while(index!=-1){
        System.out.println("'o' found at index: " +index);
        index= str.indexOf('o', index+1);
    }
    }
}


//8️⃣String Conversion (toLowerCase(), toUpperCase(), trim())
/*public class Stringg {
    public static void main(String[] args) {
        String str = "  Hello Java  ";
        System.out.println(str.toLowerCase()); // hello java
        System.out.println(str.toUpperCase()); // HELLO JAVA
        System.out.println(str.trim()); // "Hello Java" (removes spaces)
    }
}*/
// 9️⃣ String Replacement (replace(), replaceAll())

/*class Stringg {
    public static void main(String[] args){
        String str= "java is fun";
        System.out.println(str.replace("java", "Fun"));
        System.out.println(str.replaceAll("","_"));
    }
}*/

//🔟 String reversal

/*class Stringg{
    public static void main(String[ ] args){
        String str= "Hello world";
        String reverse=" ";
        for(int i=str.length()-1; i>=0; i--){
            reverse+= str.charAt(i);
        }
        System.out.println(reverse);
    }
}*/
/*class Stringg{
    public static void main(String[ ] args) {
        StringBuilder sb = new StringBuilder("hello world");
        String reverse = sb.reverse().toString();
        System.out.println(sb);
    }
}*/


