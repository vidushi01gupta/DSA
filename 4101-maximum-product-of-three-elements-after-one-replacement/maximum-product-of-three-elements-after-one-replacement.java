class Solution {
    public static long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        long x=100000;
        long ans1= x*nums[n-1]*nums[n-2];
        long ans2=x*nums[0]*nums[1];
        long ans3=-x*nums[0]*nums[n-1];
        long ans4=-x*nums[n-1]*nums[n-2];
        return Math.max(Math.max(ans1,ans2),Math.max(ans3,ans4));
        
    }
}