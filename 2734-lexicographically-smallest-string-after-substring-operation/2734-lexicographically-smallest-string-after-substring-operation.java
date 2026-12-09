
class Solution {
    public String smallestString(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;

        int i = 0;

        // Skip all leading 'a'
        while (i < n && arr[i] == 'a') {
            i++;
        }

        // If all characters are 'a'
        if (i == n) {
            arr[n - 1] = 'z';
            return new String(arr);
        }

        // Decrease characters until we find 'a'
        while (i < n && arr[i] != 'a') {
            arr[i]--;
            i++;
        }

        return new String(arr);
    }
}
