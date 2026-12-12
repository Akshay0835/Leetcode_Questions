class Solution {
    public long maxProduct(int[] nums) {
        long max1=0;
        long max2=0;
        for(int i:nums){
            long num=Math.abs((long)i);
            if(num>max1){
                max2=max1;
                max1=num;
            }
            else if(num>max2){
                max2=num;
            }
        }
        return max1*max2*100000L;
    }
}