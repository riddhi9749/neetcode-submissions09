
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //Key = sorted string, Value = list of anagrams
        HashMap<String,List<String>> map = new HashMap<>();
        for(String str:strs){
        //Convert string to character array
        char[] chars = str.toCharArray();
        //Sort the characters
        Arrays.sort(chars);
        //Create the key and characters back to array
        String key = new String(chars);
        //If key doesn't exist.create a new list
        if(!map.containsKey(key)){
            map.put(key,new ArrayList<>());
        }
        //Add original string to its group
        map.get(key).add(str);
    }
    //Return all groups
    return new ArrayList<>(map.values());
}
}

