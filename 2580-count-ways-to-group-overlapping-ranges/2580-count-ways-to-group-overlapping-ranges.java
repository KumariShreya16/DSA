class Solution {
    public int countWays(int[][] ranges) {
        int mod=1000000007;
        Arrays.sort(ranges,(a,b)-> a[0]-b[0]);
        int groups=0;
        int end=-1;
        for(int[]range:ranges){
            if(range[0]>end){
                groups++;
                end=range[1];
            }else{
                end=Math.max(end, range[1]);
            }
        }
        int ans=1;
        for(int i=0;i<groups;i++){
            ans=(ans*2)% mod;
        }
        return ans;

    }
}