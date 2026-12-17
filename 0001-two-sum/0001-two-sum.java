public class Solution {
    public int[] twoSum(int[] nums, int target) {
        int ans[]=new int[2];
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            int flag=0;
            for(int j=n-1;j>i;j--){
                if(nums[i]+nums[j]==target){
                    flag=1;
                    ans[0]=i;
                    ans[1]=j;
                    break;
                }
            }
            if(flag==1){
                break;
            }
        }
        return ans;
    }
}