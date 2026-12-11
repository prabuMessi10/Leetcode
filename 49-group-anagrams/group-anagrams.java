class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String , ArrayList<String>> ans = new HashMap<>();
        for(String s : strs){
            char[] a = s.toCharArray();
            Arrays.sort(a);
            String ad = Arrays.toString(a);
            ans.putIfAbsent(ad,new ArrayList<>());
            ans.get(ad).add(s);
        }
        return new ArrayList<>(ans.values());
    }
}
