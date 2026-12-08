class Solution {
    public char repeatedCharacter(String s) {
        if(s.length()==2){
            return s.charAt(0);
        }
        int[] arr = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            arr[(int)a-97]++;
            if(arr[(int)a-97]==2){
                return a;
            }
        }
        return 'a';
    }
}