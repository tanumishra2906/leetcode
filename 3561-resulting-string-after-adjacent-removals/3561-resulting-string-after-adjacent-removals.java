class Solution {
    public String resultingString(String s) {

        // Ek empty StringBuilder banaya characters store karne ke liye
        StringBuilder sb=new StringBuilder();
        // String ke har character par loop chalayenge
        for (char ch:s.toCharArray()) {
            // StringBuilder ki current length nikalenge
            int n=sb.length();
            // Check karenge ki StringBuilder empty toh nahi hai
            if (n>0) {
                // Last character aur current character ka difference nikalenge
                // Math.abs negative difference ko positive bana dega
                int diff=Math.abs(sb.charAt(n-1)-ch);

                // Diff 1 matlab consecutive characters jaise ab, bc
                // Diff 25 matlab a aur z, kyunki alphabet circular hai
                if (diff==1||diff==25) {

                    // StringBuilder ka last character delete kar denge
                    sb.deleteCharAt(n-1);
                    // Current character ko bhi skip kar denge
                    // Taaki dono characters remove ho jaayein
                    continue;
                }
            }
            // Agar consecutive nahi hain ya sb empty hai
            // Toh current character ko StringBuilder mein add kar denge
            sb.append(ch);
        }
        // StringBuilder ko normal String mein convert karke return karenge
        return sb.toString();
    }
}