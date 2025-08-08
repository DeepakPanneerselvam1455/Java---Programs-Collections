/*3.Given an integer array and an integer k, find the maximum sum of any contiguous subarray of size k.
Test Case:
Input: arr = [2, 1, 5, 1, 3, 2], k = 3
Output: 9
 */

public class MaxSumSubarray {
    public static int maxSum(int[] arr, int k) {
        int n = arr.length;
        if (n < k) return -1;

        int maxSum = 0;
        for (int i = 0; i < k; i++) {
            maxSum += arr[i];
        }

        int windowSum = maxSum;
        for (int i = k; i < n; i++) {
            windowSum += arr[i] - arr[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;
        int result = maxSum(arr, k);
        System.out.println("Maximum sum of subarray of size " + k + ": " + result);
    }
}
