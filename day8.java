class Solution {
    public int pivotIndex(int[] nums) {

        int leftsum=0;
        
        int n=nums.length;
        int m=n-1;
        int total_sum=0;
        int a=0;

        for(int i = 0;i<m;i++){
            total_sum=total_sum+nums[i];
        }

        for(int j = 0;j<m;j++){
            if(leftsum==total_sum-leftsum-nums[j]){
                a=nums[j];
            }
            else{
                leftsum=leftsum+nums[j];
            }
        }
    return a;}


     
    }
