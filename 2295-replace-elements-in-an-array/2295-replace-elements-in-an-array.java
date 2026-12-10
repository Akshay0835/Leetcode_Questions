class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int len=operations.length;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<len;i++){
            int num=operations[i][0];
            int rep=operations[i][1];
            int index=map.get(num);
            map.remove(num);
            map.put(rep,index);
            nums[index]=rep;
        }
        return nums;
    }
}