class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            int a = nums[i];
            for (int j = i+1; j < nums.length - 1; j++) {
                int b = nums[j];
                for (int k = j+1; k < nums.length; k++) {
                    if (nums[k] + a + b == 0) {
                        result.add(Arrays.asList(a, b, nums[k]));
                    }
                }
            }
        }

        return new ArrayList<>(result);
    }
}
