class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> unique = new HashSet<Integer>();

        for(int num : nums){
            if(!unique.add(num)){
                return true;
            }
        }
        return false;
    }
}