class Solution {
    public int averageValue(int[] nums) {
        int n=nums.length;
        int count=0;
         int sum=0;
        for(int i=0;i<n;i++){
            if(nums[i]%6==0){
            sum+=nums[i];
            count++;
            }
        }
    
    if(count==0){
        return 0;
    }
    return sum/count;
}
}
           
             