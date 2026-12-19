class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans="";
        // Array ke starting se words ko jodenge
        for (int i = 0; i < words.length; i++) {
            ans = ans + words[i];
            // Agar combined string s ke equal ho gayi
            if (ans.equals(s)) {
                return true;
            }
            // Agar s ki length se badi ho gayi
            // toh aage match hona possible nahi hai
            if (ans.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}
        
/* Is question mein humein ek string `s` aur ek string array `words` diya gaya hai. Humein check karna hai ki kya `words` ke starting elements ko order mein ek-ek karke concatenate (jodkar) hum given string `s` bana sakte hain ya nahi. Matlab array ke first element se start karna hai aur consecutive words ko jodte jaana hai. Har baar check karenge ki jo combined string bani hai (`ans`), kya woh given string `s` ke equal hai. Agar equal ho jaati hai toh `true` return karenge, otherwise agar saare words use karne ke baad bhi equal nahi hoti toh `false` return karenge. Beech ke words skip ya rearrange nahi kar sakte. */