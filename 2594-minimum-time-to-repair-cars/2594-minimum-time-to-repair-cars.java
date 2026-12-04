class Solution {
    public long repairCars(int[] ranks, int cars) {
        long minRank=ranks[0];
        for(int r:ranks){
            minRank=Math.min(minRank,r);
        }
        long left=1;
        long right=minRank * (long)cars*cars;
        long ans=right;

        while(left<=right){
            long mid=left+(right-left)/2;
            long totalCars=0;
 
            for(int r:ranks){
                totalCars += (long)Math.sqrt(mid/r);
            }
            if(totalCars >=cars){
                ans=mid;
                right=mid-1;
                
            }else{
                left=mid+1;
            }


        }
        return ans;
    }
}