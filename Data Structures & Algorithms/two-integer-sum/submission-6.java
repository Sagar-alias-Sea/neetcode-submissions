class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] res = new int[2];

        for(int i = 0; i<nums.length; i++){
            int b = target - nums[i];

            if(map.containsKey(b)){
                res[0] = i;
                res[1] = map.get(b);
                Arrays.sort(res);
                return res;
            }
            map.put(nums[i], i);
        }
        return res;
    }
}
