class Solution {
    public boolean isAnagram(String s1, String s2) {
        int[] arr = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            char a = s1.charAt(i);
            arr[(int)a-97]++;
        }
        for (int i = 0; i < s2.length(); i++) {
            char a = s2.charAt(i);
            arr[(int)a-97] --;
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=0){
                return false;
            }
        }
        return true;
    }
}