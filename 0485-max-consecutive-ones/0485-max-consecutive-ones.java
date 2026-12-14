class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int mcount=0;
        int count=0;
      for(int i=0;i<nums.length;i++){
        
        if(nums[i]==1){
            count++;
        }
        else{
            count=0;
        }
        if(count>mcount){
            mcount=count;
        }

      }  
      return mcount;
    }
}