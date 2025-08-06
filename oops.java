/*class Pen{
    String color;
    String type;
    void write(){
        System.out.println("writing something ...........");
    }
    public void printColor(){
        System.out.println(this.color);

    }
}

public class oops{
    public static void main(String[] args){
       Pen pen1=new Pen();
       pen1.color="blue";
       pen1.type="ballpen";

       Pen pen2= new Pen();
       pen2.color="yellow";
       pen2.type="Gel pen";

        System.out.print("Pen1 Color: ");
         pen1.printColor();

        System.out.print("Pen2 Color: ");
       pen2.printColor();

    }
}*/



// ------------> 1. Encapsulation <------------

/* binding the data and function into single class */
/*class Student {
    private String name;  // ✅ Private variable (data hiding)
    private int age;

    // ✅ Setter method to set the name
    public void setName(String name) {
        this.name = name;
    }

    // ✅ Getter method to get the name
    public String getName() {
        return this.name;
    }

    // ✅ Setter method to set the Age
    public void setAge(int age) {
        this.age = age;
    }

    // ✅ Getter method to get the Age
    public int getAge() {
        return this.age;
    }

}
public class oops{
    public static void main(String[] args){
        Student s1= new Student();
        s1.setName("Nishant");
        s1.setAge(22);

        Student s2 = new Student();
        s2.setName("Aman");  // ✅ Using setter method
        s2.setAge(45);

        System.out.println(s1.getName());
        System.out.println(s2.getAge());
    }
}
*/
// ------------>2. Polymorphism <------------------
                 //--->1.Method Overloading<-----
/*class student {
    String name;
    int age;
      // Method overloading
    public void printInfo(String name){
        System.out.println(name);
    }
    public void printInfo(int age){
        System.out.println(age);
    }
    public void printInfo(String name, int age){
        System.out.println(name+ " " + age);
    }
}
public class oops{
    public static void main(String[] args){
student s1= new student();
s1.name="Nishant";
s1.age=22;
s1.printInfo(s1.name, s1.age);
    }
}*/
               //------>2.Method overriding<------
/*
*1.Same Method Signature: Parent aur child class mein method ka naam aur parameters same hone chahiye.
2.Access Modifier: Overridden method ka access modifier same ya more accessible hona chahiye (e.g., public can be overridden as public or protected).
3.Method in Subclass: Subclass mein method ko redefine kiya jata hai.
4.@Override Annotation: Java mein method overriding ko mark karne ke liye @Override annotation ka use kiya jata hai (ye optional hai, lekin recommended hai).
5.Runtime Polymorphism: Method overriding runtime polymorphism ka example hai*/
//..........
/*class Animal{
    public void sound() {
        System.out.println("all type of animal make a sound");
    }
}
class Dog extends Animal{
    @Override
    public void sound (){
        System.out.println("dogs barks");
    }
        }
class oops{
    public static void main(String[] args){
        Animal animal =  new Animal();
        animal.sound();

        Dog dog = new Dog();
        dog.sound();

        Animal animalDog= new Dog();
        animalDog.sound();
    }
}*/

//----------------->Inheritance<--------------
/* This is normal example of inheritance*/
 /*class Pen{

    String color;
    String type;            // Ball pen , gel

    public void write(){
        System.out.println("writing Something  ");
    }
 }

 class Marker extends Pen{
    void highlight(){
        System.out.println("highlighting text......");
    }
 }
public class oops {
 public static void main(String[] args){
     Marker pen1= new Marker(); // type ismein hoga class ka naam aur object hai ye
     pen1.color="blue";
     pen1.type="ballpen";

     pen1.write();
     pen1.highlight();

 }
}*/

//----------->type of inheritance :- 1. Single inheritance <-------
/*class Shap{
    public void area(){
        System.out.println("Display the Area :");
    }
}
class Triangle extends Shap{
    public void area(int l, int h){
        System.out.println(0.5*l*h);
    }
}
class oops{
    public static void main(String [] args){
       Triangle t1= new Triangle();
       t1.area(2,3);
    }
}*/
//------------->2. Multiple Inheritance (ismein 2 se jayeda inheritance level hote hai )<-------------
// ------------>3. hierarchial inheritance (ismien base class cconnect to another base class)<------------
/*class Shap{
    public void area(){
        System.out.println("Display the Area :");
    }
}
class Triangle extends Shap{
    public void area(int l, int h){
        System.out.println(0.5*l*h);
    }
}
class Circle extends Shap{
    public void area(int r){
        System.out.println((3.14)*r*r);
    }
}
class oops{
    public static void main(String [] args){
        Triangle t1= new Triangle();
        t1.area(2,3);

        Circle c1= new Circle();
        System.out.println("print area of circle : ");
        c1.area(2);
    }
}*/
//----------->4.Hybrid inheritance   <-----------
//                  /    \
//                        \


//--------------->4. Abstraction <-----------


//------>4.1 abstraction class <---------
/*
An abstract class must be declared with an abstract keyword.
it can have abstract and non-abstract methods.
It cannot be instantiated.
It can have constructors and static methods also.
It can have final methods which will force the subclass not to change the body
the method.
*/
 /*abstract class Animal{    // ye ek khyal hai jise show karne ki koi jarurat nahi hai
    abstract void walk();
}
class Horse extends Animal{
    public void walk(){
        System.out.println("horse walk on his 4 leg");
    }
}
class chicken extends Animal{
    public void walk(){
        System.out.println("walk on 2 legs");
    }
}
class oops{
    public static void main(String[] args){
Horse horse= new Horse();
horse.walk();
    }
}*/
//--------->4.2 Interfce<---------

/*ismein ccomplete abstraction hota hai class ka by using (interface) */

/*interface Animal{
    public void walk();
    default void eats(){
        System.out.println("default eating behavior");
    }
}
class Horse implements Animal{
    public void walk(){
        System.out.println("walk on his 4 legs");
    }
    public void eats(){
        System.out.println("all animal eats food");
    }
}
class oops{
    public static void main(String [] args){
        Horse horse= new Horse();
        horse.walk();
        horse.eats();
    }
}
*/