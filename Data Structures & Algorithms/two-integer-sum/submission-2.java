class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> numMap = new HashMap<Integer, Integer>();
        int[] found = new int[2];
        for(int i=0; i < nums.length; i ++){
            int diff = target - nums[i];
            Integer foundIndex = numMap.get(diff);
            if(foundIndex != null && foundIndex != i){
                found[0] = foundIndex;
                found[1] = i;
            }
            numMap.put(nums[i], i);
        }

        return found;
    }
}
