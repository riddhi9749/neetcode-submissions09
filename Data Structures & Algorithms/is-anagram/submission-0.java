class Solution {
    public boolean isAnagram(String s, String t) {
     
        if(t.length()!=s.length()){
            return false;
        }
        HashMap<Character,Integer>map = new HashMap<>();
        //Count Characters of s
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        //Remove charaters of t
        for(char c:t.toCharArray()){
            if(!map.containsKey(c)){
                return false;
            }
            map.put(c,map.get(c)-1);
            if(map.get(c)==0){
                map.remove(c);
            }
        }

       return map.isEmpty();

    }
}
