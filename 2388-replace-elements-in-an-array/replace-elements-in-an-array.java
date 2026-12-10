class Solution {
    public static int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int op[]: operations){
            int oldnum=op[0];
            int newnum=op[1];
            int index=map.get(oldnum);
            nums[index]=newnum;
            map.remove(oldnum);
            map.put(newnum,index);
        }
        return nums;
        
    }
}