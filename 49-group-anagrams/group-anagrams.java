class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> mp=new HashMap<>();
        int n=strs.length;
        for(int i=0;i<n;i++)
        {
            String s=strs[i];
            char[] charr=s.toCharArray();
            Arrays.sort(charr);
            String key=new String(charr);
            if(!mp.containsKey(key))
            {
                mp.put(key,new ArrayList<>());
            }
            mp.get(key).add(s);
        }
        List<List<String>> ans=new ArrayList<>(mp.values());
        return ans;
        
    }
}
