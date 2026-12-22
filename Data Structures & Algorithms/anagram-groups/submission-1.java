class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs.length == 0)
            return new ArrayList();
        HashMap<String, List> ansMap = new HashMap<>(); 

        for(String s : strs){
            char[] c = s.toCharArray();
            Arrays.sort(c);
            String key = new String(c);
            
            
            ansMap.putIfAbsent(key, new ArrayList());
            ansMap.get(key).add(s);

        }
        return new ArrayList(ansMap.values());
        
    }
}
