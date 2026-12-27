class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> freqMap = new HashMap<>();

        int[] res = new int[k];
        
        for(int num: nums){
            freqMap.put(num, freqMap.getOrDefault(num, 0)+1);
        }

        List<Integer>[] bucket = new List[nums.length+1];
        int count = 0;

        for (int key : freqMap.keySet()) {
            int frequency = freqMap.get(key);
            if(bucket[frequency] == null){
                bucket[frequency] = new ArrayList<>();
            }
            bucket[frequency].add(key);
        }

        for(int i = bucket.length-1; i>=0 && count<k; i--){
            if(bucket[i]!=null){
                for(Integer integer : bucket[i]){
                    res[count++] = integer;
                }
            }
        }

        return res;

        
    }
}
