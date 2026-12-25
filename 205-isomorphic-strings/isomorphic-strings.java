class Solution {
    public boolean isIsomorphic(String s, String t) {
        int arrs[]=new int[256];
        int arrt[]=new int[256];
        for(int i=0;i<s.length();i++){
            char chs=s.charAt(i);
            char cht=t.charAt(i);
            if(arrs[chs]!=arrt[cht]){
                return false;
            }
            arrs[chs]=i+1;
            arrt[cht]=i+1;
        }
        return true;
    }
}