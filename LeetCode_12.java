// conver the number into romans letter

/*public class LeetCode_12 {
    public String roman(int num){
        String roman="";
        int[] value= {1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] romanletter={"M", "CM","D", "CD","C","XC","L","XL","X","IX","V","IV","I"};
        for(int i=0; i<value.length; i++){
            while(num>=value[i]){
                roman+= romanletter[i];
                num= num-value[i];
            }
        }
        return roman;
    }
    public static void main(String[] args){
       // int num=3749;
        LeetCode_12 obj= new LeetCode_12();
        String object= obj.roman(3749);
        System.out.println("roman letter are : "+ object);
    }
}
*/

class LeetCode_12{
    public String intToRoman (int num){
        String roman="";
        int[] value= {1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] romanletter={"M", "CM","D", "CD","C","XC","L","XL","X","IX","V","IV","I"};

        for(int i=0; i<value.length; i++){
            while(num>= value[i]){
                roman += romanletter[i];
                num= num- value[i];
            }
        }
        return roman;

    }

    public static void main(String[] args){
        LeetCode_12 A= new LeetCode_12();
        String output =A.intToRoman(2500);
        System.out.println(output);
    }
}


