class Solution {
    public void rotate(int[] nums, int k) {
        int[] a=new int[nums.length];
        int n=nums.length;
        if(k>=n){
        k = k % n;}
        for(int i=0;i<n;i++){
            int newind=(i+k)%n;
             a[newind]=nums[i];
            
        }
        for(int i = 0; i < n; i++) {
    nums[i] = a[i];

}        

        
    }
}