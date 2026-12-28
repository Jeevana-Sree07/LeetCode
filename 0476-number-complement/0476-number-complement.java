class Solution {
    public int findComplement(int num) {
       int b=0;
       int n=num;
       while(num>0){
        b++;
        num=num>>1;
       } 
       int m=0;
       while(b>0){
        m=(m<<1)|1;
        b--;
       }
       int ans=n^m;
       return ans;
    }
}