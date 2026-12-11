class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> nummap = new HashMap<>();

        int[] result = new int[2];

        for(int i = 0; i < nums.length; i++){
            int diff = target - nums[i];

            Integer found = nummap.get(diff);

            if(found != null && found != i){
                result[0] = found;
                result[1] = i;
            }

            nummap.put(nums[i], i);
        }

        return result;
    }
}
