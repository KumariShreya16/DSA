class Solution {
    public int minFlips(String s) {
        int n = s.length();
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != (i % 2 == 0 ? '0' : '1')) {
                count++;
            }
        }
        int ans = Math.min(count, n - count);
        for (int i = 0; i < n; i++) {

            // Remove outgoing character
            if (s.charAt(i) != (i % 2 == 0 ? '0' : '1')) {
                count--;
            }

            // Add incoming character
            int j = i + n;
            if (s.charAt(i) != (j % 2 == 0 ? '0' : '1')) {
                count++;
            }
            ans = Math.min(ans, Math.min(count, n - count));
        }
        return ans;
    }
}
