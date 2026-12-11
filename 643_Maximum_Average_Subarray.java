class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int i=0;
        double k1=k;
        double max;
        double Average = -10000;
        double sum=0;
        for(int j=0; j<n; j++){
            sum=sum+nums[j];
            if((j-i)==(k1-1)){
                max = (sum/k);
                if(max>Average){
                    Average = max;
                }
                sum=sum-nums[i];
                i++;
            }
        }
    return Average;
    }
}
