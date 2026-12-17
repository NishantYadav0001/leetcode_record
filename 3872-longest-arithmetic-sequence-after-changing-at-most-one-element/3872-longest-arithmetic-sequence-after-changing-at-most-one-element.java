import java.util.Arrays;

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] leftPrecompute = new int[n];
        int[] rightPrecompute = new int[n];
        int diff = nums[1] - nums[0];

        int leftMax = 2;
        int rightMax = 2;
        Arrays.fill(leftPrecompute, 1);
        Arrays.fill(rightPrecompute, 1);

        for (int i = 1; i < n; i++) {
            if (nums[i] - nums[i - 1] == diff) {
                leftPrecompute[i] = leftPrecompute[i - 1] + 1;
            } else {
                diff = nums[i] - nums[i - 1];
                leftPrecompute[i] = 2;
            }
            leftMax = Math.max(leftMax, leftPrecompute[i]);
        }

        diff = nums[n - 1] - nums[n - 2];
        for (int i = n - 2; i >= 0; i--) {
            if (diff == nums[i + 1] - nums[i]) {
                rightPrecompute[i] = rightPrecompute[i + 1] + 1;
            } else {
                diff = nums[i + 1] - nums[i];
                rightPrecompute[i] = 2;
            }
            rightMax = Math.max(rightMax, rightPrecompute[i]);
        }

        int result = Math.max(rightMax, leftMax);

        for (int i = 0; i < n; i++) {
            if (i > 0 && i < n - 1 && (nums[i + 1] - nums[i - 1]) % 2 == 0) {
                int d = (nums[i + 1] - nums[i - 1]) / 2;
                int leftLen = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? leftPrecompute[i - 1] : 1;
                int rightLen = (i <= n - 3 && nums[i + 2] - nums[i + 1] == d) ? rightPrecompute[i + 1] : 1;
                result = Math.max(result, leftLen + rightLen + 1);
            }
            if (i > 0) {
                result = Math.max(result, leftPrecompute[i - 1] + 1);
            }
            if (i < n - 1) {
                result = Math.max(result, rightPrecompute[i + 1] + 1);
            }
        }

        return result;
    }
}