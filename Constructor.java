// constructor ko value initialized karne ke liye kiya jata hai
//--------->1. Non parameterized Constructors<----------

/*class MyStudent{
    String name;
    int age;
    public void printInfo(){
        System.out.println(this.name );
        System.out.println(this.age);
    }
     MyStudent() {
        System.out.println("Non-parameterized constructor called");
    }

}
public class Constructor {
    public static void main(String[] args){
        MyStudent s1= new MyStudent();
        s1.name="nishant";
        s1.age=22;
        s1.printInfo();
    }


}*/


// ---------->2. Parameterized<-----------
/*class Mystud nt{
    String name ;
    int age;
    public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
    Mystudent(String name , int age){
        this.age= age;
        this.name=name;
    }
}
public class Constructor{
    public static void main(String[] args){
        Mystudent s1 =new Mystudent("nisahnt ", 11);
        s1.printInfo();
    }
}*/

//--------->3. Copy Construction<----------
class Mystudent{
    String name ;
    int age;
    public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
    Mystudent(Mystudent s2){
        this.age= s2.age;
        this.name=s2.name;
    }
    Mystudent(){
    }
}
public class Constructor{
    public static void main(String[] args){
        Mystudent s1= new Mystudent();
        s1.name = "nishant";
        s1.age=22;


        Mystudent s2 =new Mystudent(s1);
        s2.printInfo();
    }
}
