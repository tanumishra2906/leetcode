class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        // Step 1: Har string kitni baar aayi hai, count karo
        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        // Step 2: Array ko dobara traverse karo
        for (String s : arr) {
            // Agar string sirf ek baar aayi hai
            if (map.get(s) == 1) {
                k--;  // Ek distinct string mil gayi, k kam karo
                // Agar k zero ho gaya, toh answer mil gaya
                if (k == 0) {
                    return s;
                }
            }
        }
        // Agar kth distinct string nahi mili toh empty string return karo
        return "";
    }
}

