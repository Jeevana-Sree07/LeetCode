class Solution {
    public int binaryGap(int n) {
       int max=0;
      int i=-1;
        int diff=0;
        for(int j=0;j<31;j++){
            if((n&(1<<j))!=0){
                if(i!=-1){
                diff=j-i;
                if(diff>max){
                    max=diff;
                }
                }
                  i=j;
        }
       }
       return max; 
    }
}