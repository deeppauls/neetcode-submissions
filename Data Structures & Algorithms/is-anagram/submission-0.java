class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        int[] countArray = new int[26];

        for(int i=0; i<s.length(); i++){
            countArray[s.charAt(i)-'a']++;
            countArray[t.charAt(i)-'a']--;
        }
        for(int j=0; j<countArray.length; j++){
            if(countArray[j]!=0){
                return false;
            }
        }
        return true;
    }
}
