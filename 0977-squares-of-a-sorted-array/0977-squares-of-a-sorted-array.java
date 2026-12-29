class Solution {
    public int[] sortedSquares(int[] nums) {

        int n=nums.length;
        int res[]=new int[n];   
        int i=0;
        int j=n-1;
        int id=n-1;

        while(i<=j){
            if(nums[i]*nums[i]>nums[j]*nums[j]){
                res[id]=nums[i]*nums[i];
                i++;
                id--;
            }else{
                res[id]=nums[j]*nums[j];
                id--;
                j--;
            }
           
        }
        return res;
    }
    
}
