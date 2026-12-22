class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int a=0, b = numbers.length -1;

        int[] result = new int[2];

        for(int i = 0; i < numbers.length; i ++){
            if ((numbers[a] + numbers[b] == target) && a!=b){
                result[0] = numbers[a];
                result[1] = numbers[b];
                break;
            }else if (numbers[a] + numbers[b] > target){
                b--;
            }else{
                a++;
            }
        }

        return result;
    }
}
