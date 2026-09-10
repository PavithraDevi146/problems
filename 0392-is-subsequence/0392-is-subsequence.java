class Solution {
    public boolean isSubsequence(String s, String t) {
        int len_s= s.length();
        int len_t=t.length();
        int i=0;
        int j=0;
        while(i<len_s && j<len_t){
            if(s.charAt(i)==t.charAt(j)){
                i++;
            }
            j++;
        }
        return i==len_s;
    }
}