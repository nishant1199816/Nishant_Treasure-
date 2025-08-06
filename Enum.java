//enum Kya Hota Hai?
/*Java mein enum ek special data type hai jo fix set of constant values ko represent karta hai. Ye basically constant values ka ek group hota hai jo ek specific category ko define karta hai.

enum Kyu Use Karte Hain?
✅ Jab ek variable sirf kuch predefined values hi le sakta ho, tab enum useful hota hai.
✅ enum type safety provide karta hai, yani koi invalid value assign nahi ho sakti.
✅ Code zyada readable aur maintainable hota hai.
✅ Enum ka ek fixed set hota hai, naye values add nahi ho sakti.
✅ Enums ke andar fields aur methods bhi ho sakte hain.*/

//------->Code..<------
/*enum day{ Monday, tuesday, wednesday, thursday, friday, saturday, sunday ;}

public class Enum {
    public static void main(String[] args){
        day today= day.wednesday;
        System.out.println("today day is :"+ today );
    }
}
*/

//-----> Enum with Fields & Methods <------
/*Maan lo ki aapko ek T-shirt ke size aur uska price define karna hai. Aap enum ka use karke isse kar sakte ho:*/
enum size{
    small(30), medium(40),large(50) ;
    private int prize;
    size(int prize){
        this.prize=prize;
    }
    public int getPrize(){
        return prize;
    }
}
public class Enum{
    public static void main(String[] args){
        size s= size.large;
        System.out.println("Size: "+ s +", price:" +s.getPrize() );
    }
}