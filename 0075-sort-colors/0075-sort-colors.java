class Solution {
    public void sortColors(int[] nums) {
        int n=nums.length;
        int i=0;
        int j=0;
        int k=n-1;
        int temp=0;

        while(j<=k){
            if(nums[j]==1){
                j++;
            }else if(nums[j]==2){
                temp=nums[j];
                nums[j]=nums[k];
                nums[k]=temp;
                k--;
            }else{
                temp=nums[j];
                nums[j]=nums[i];
                nums[i]=temp;
                i++;
                j++;
            }
        }
    }
}