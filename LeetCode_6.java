
class LeetCode_6 {
    public String convert(String s, int numRows) {
        String[] ans= new String[numRows]; //ek String arr ans banaya

        for(int i=0; i<numRows; i++) ans[i]="";// har row ko empty string("") se initiate kiya

        int i=0;
        while(i<s.length()){
            for(int index=0; index<numRows && i<s.length(); index++){
                ans[index]+=s.charAt(i++);
            }
            for(int index=numRows-2;index>0 && i<s.length(); index--){
                ans[index]+=s.charAt(i++);
            }
        }
        // sabhi Strings ko ek saath concatenate (jod) karke ek final string banana
        String result="";  // empty string jo final result ko store karegi
        for(String str:ans){    // ans ko string mein convert kiya then
            result+=str;
        }
        return result;

    }
    public static void main(String[] args){
       // String s= "PAYPALISHIRING";
        LeetCode_6 obj= new LeetCode_6();
       String output= obj.convert("PAYPALISHIRING", 3);
        System.out.println(output);
    }
}