/*import java.util.HashMap;
import java.util.Map;

public class LeetCode_13 {
    public int romanToInt(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);    map.put('V', 5);
        map.put('X', 10);   map.put('L', 50);
        map.put('C', 100);  map.put('D', 500);
        map.put('M', 1000);

        int result = 0;

        for (int i = 0; i < s.length(); i++) { // map se current roman letter ka integer value nikala
                                               // s= "IX", then s.charAt(0)-> 'I'->curr=1
                                                            //  s.charAt(1)->'X'->map.get('X')=10
            int curr = map.get(s.charAt(i));

            if (i + 1 < s.length() && curr < map.get(s.charAt(i + 1))) {
                result -= curr;
            } else {
                result += curr;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        LeetCode_13 obj = new LeetCode_13();
        String roman = "MMMDCCXLIX"; // 3749
        int num = obj.romanToInt(roman);
        System.out.println("Integer value: " + num);
    }
}
*/

import java.util.*;
class LeetCode_13{
    public int romanTOnumber(String s){
        Map<Character, Integer> map= new HashMap<>();
        map.put('I', 1);    map.put('V', 5);
        map.put('X', 10);   map.put('L', 50);
        map.put('C', 100);  map.put('D', 500);
        map.put('M', 1000);
        int result= 0;

        for(int i=0; i<s.length(); i++){
            int curr =map.get(s.charAt(i));
            if(i+1<s.length() && curr<s.charAt(i+1)){
                result-= curr;
            }else{
                result+=curr;
            }
        }
        return result;

    }
    public static void main(String[] args){
        LeetCode_13 m= new LeetCode_13();
        int output=m.romanTOnumber("MMD");
        System.out.println(output);
    }
}
