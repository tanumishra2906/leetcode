class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);
        Set<Integer> set = new HashSet<>();
        // 4 buttons ke 16 possible combinations check karenge
        for (int mask = 0; mask < 16; mask++) {
            // Har button kitni baar press hua, uska parity check
            int bits = Integer.bitCount(mask);
            // Exactly presses button press hone chahiye
            // Extra presses same button ko 2 baar press karke kar sakte hain
            if (bits > presses || (presses - bits) % 2 != 0) {
                continue;
            }
            int state = 0;
            // Har bulb ki final condition check karenge
            for (int i = 0; i < n; i++) {
                int bulb = 1;
                // Button 1: Saare bulbs flip
                if ((mask & 1) != 0) bulb ^= 1;
                // Button 2: Even numbered bulbs flip
                if ((mask & 2) != 0 && (i + 1) % 2 == 0) bulb ^= 1;
                // Button 3: Odd numbered bulbs flip
                if ((mask & 4) != 0 && (i + 1) % 2 == 1) bulb ^= 1;
                // Button 4: 1, 4, 7, 10... wale bulbs flip
                if ((mask & 8) != 0 && (i % 3) == 0) bulb ^= 1;
                // Bulb ki final state ko bitmask mein store karenge
                state |= (bulb << i);
            }
            // Set duplicate combinations ko automatically remove karega
            set.add(state);
        }
        return set.size();
    }
}
