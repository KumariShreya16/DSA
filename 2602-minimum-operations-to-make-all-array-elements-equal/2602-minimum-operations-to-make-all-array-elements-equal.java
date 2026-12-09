
class Solution {
    public List<Long> minOperations(int[] nums, int[] queries) {

        Arrays.sort(nums);
        int n = nums.length;

        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        List<Long> ans = new ArrayList<>();

        for (int x : queries) {
            int idx = lowerBound(nums, x);

            long left = (long)x * idx - prefix[idx];

            long right = prefix[n] - prefix[idx]
                       - (long)x * (n - idx);

            ans.add(left + right);
        }

        return ans;
    }

    int lowerBound(int[] nums, int x) {
        int low = 0, high = nums.length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] < x)
                low = mid + 1;
            else
                high = mid;
        }

        return low;
    }
}
