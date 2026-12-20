class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];
        for(int i = 1;i<strs.length;i++){
            while(strs[i].indexOf(prefix)!=0){ //indexOf means at which position substring matches with its prefix
                prefix = prefix.substring(0, prefix.length() - 1);// triming the prefix from end bcoz substring is not matching prefix
                if(prefix.length()==0){
                    return "";
                }
            }



        }
        return prefix;
    }
}