class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int cnt=0;
        int x=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                cnt++;
                x=Math.max(x,cnt);
            }else{
                cnt=0;
            }
        }
        return x;
    }
}