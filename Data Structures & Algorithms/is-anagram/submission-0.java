class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> sMap = new HashMap<>();
        HashMap<Character,Integer> tMap = new HashMap<>();
        for(char sh : s.toCharArray()){
            sMap.put(sh,sMap.getOrDefault(sh,0)+1);
        }
        for(char th : t.toCharArray()){
            tMap.put(th,tMap.getOrDefault(th,0)+1);
        }
        return sMap.equals(tMap);
    }
}
