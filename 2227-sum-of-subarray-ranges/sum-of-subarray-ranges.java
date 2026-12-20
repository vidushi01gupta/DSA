class Solution {
    public static long subArrayRanges(int[] nums) {
        int n=nums.length;
        long sum=0;
        
        for(int i=0;i<n;i++){
            int lar=nums[i];
            int small=nums[i];
            for(int j=i;j<nums.length;j++){
                lar=Math.max(lar,nums[j]);
                small=Math.min(small,nums[j]);
                sum+=(long)lar-small;
            }
        }
        return sum;
        
    }
}