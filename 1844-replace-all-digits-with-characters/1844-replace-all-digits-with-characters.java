class Solution {
    public String replaceDigits(String s) {
       char[] arr = s.toCharArray();
       for(int i=1; i<arr.length; i+=2){
        int digit = arr[i] -'0';
        arr[i] = (char)(arr[i-1]+digit);

       } 
       return new String(arr);
    }
}


/*  ek string di hai "a1b2c3d4e" jisme alphabets aur numbers hain.
 sirf numbers ko replace karna hai, alphabets ko nahi.
Har number ke just pehle jo alphabet hai, usse utna aage badhna hai jitna number likha hai.
- a1 → a se 1 step aage → b
- b2 → b se 2 steps aage → d
- c3 → c se 3 steps aage → f
- d4 → d se 4 steps aage → h */