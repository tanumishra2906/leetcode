
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Existing bulbs ki coverage difference array mein mark karo
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int ans = 0;
        int cover = 0;

        for (int i = 0; i < n; i++) {

            cover += diff[i];

            // Agar current position invisible hai
            if (cover == 0) {

                ans++;

                // Naya bulb i+1 par lagayenge
                int pos = Math.min(i + 1, n - 1);

                // Is bulb ki coverage current position se
                // maximum 3 positions tak jayegi
                int left = Math.max(0, pos - 1);
                int right = Math.min(n - 1, pos + 1);

                diff[left]++;
                diff[right + 1]--;
                
                // Current position ki new coverage add karo
                cover++;
            }
        }

        return ans;
    }
}


