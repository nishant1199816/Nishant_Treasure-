class LeetCode_8 {
    public int myAtoi(String s) {
        int sign=1;
        long result=0;
        int i=0;
// 1. Ignore leading whitespaces
        while (i<s.length() && s.charAt(i)==' '){
            i++;
        }
        // 2. Handle optional sign
        if(i<s.length() && s.charAt(i)=='+'){
            sign=1;
            i++;
        }else if(i<s.length() && s.charAt(i)=='-'){
            sign =-1;
            i++;
        }
        // 3. Convert digits and handle non-digit break
        while (i < s.length() && Character.isDigit(s.charAt(i))) {
            result = result * 10 + (s.charAt(i) - '0');

            // 4. Clamp if out of 32-bit range
            if (sign * result > Integer.MAX_VALUE) return Integer.MAX_VALUE;
            if (sign * result < Integer.MIN_VALUE) return Integer.MIN_VALUE;

            i++;
        }
        return(int) (sign * result);
    }
}