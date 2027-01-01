public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1;
        int high = n;
        while (low<high) {
            // Mid nikal rahe hain to check kar sake ki version bad hai ya good
            int mid =low+(high-low)/2;
            if (isBadVersion(mid)) {
                // Agar mid bad hai, toh first bad version mid ya uske left mein ho sakta hai
                high = mid;
            } else {
                // Agar mid good hai, toh first bad version mid ke right mein hi milega
                low = mid + 1;
            }
        }
        // Jab low aur high equal ho jayenge, wahi first bad version hoga
        return low;
    }
}

