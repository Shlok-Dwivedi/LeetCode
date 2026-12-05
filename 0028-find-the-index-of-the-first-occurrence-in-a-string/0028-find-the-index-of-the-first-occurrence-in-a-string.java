class Solution {
    public int strStr(String haystack, String needle) {
        int needle_pointer=0;
        for(int i=0;i<haystack.length();i++){
            if (haystack.charAt(i)==needle.charAt(needle_pointer)){
                needle_pointer++;
            }
            else{
                i=i-needle_pointer;
                needle_pointer=0;
            }
            if(needle_pointer==needle.length()){
                return (i-needle.length()+1);
            }
        }
        return -1;
    }
}