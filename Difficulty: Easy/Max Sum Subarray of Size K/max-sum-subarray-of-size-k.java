class Solution {
  public int maxSubarraySum(int[] arr, int k) {
    int sum = 0;
    int maxSum = Integer.MIN_VALUE;
    int n = arr.length;
    
    if(n==1 && k==1){
        return arr[0];
    }

    for (int i = 0; i < k; i++) {
      sum += arr[i];
    }
    maxSum = Math.max(sum, maxSum);
    int firstIndex = 0;
    int lastIndex = k;

    while (firstIndex <= n - k-1) {
      sum = sum + arr[lastIndex] - arr[firstIndex];
      maxSum = Math.max(sum, maxSum);
      firstIndex++;
      lastIndex++;
    }
    return maxSum;
  }
}