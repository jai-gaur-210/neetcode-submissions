class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int k = 1;
        int ans = Integer.MIN_VALUE;
        for(int i : nums){
            k = i*k;
            ans = Math.max(ans, k);
            if(k == 0){
                k = 1;
            }
        }
        k = 1;
        for(int i=n-1; i>=0; i--){
            k = nums[i]*k;
            ans = Math.max(ans, k);
            if(k == 0){
                k = 1;
            }
        }
        return ans;
    }
}
