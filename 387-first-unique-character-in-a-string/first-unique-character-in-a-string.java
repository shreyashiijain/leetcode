class Solution {
    public int firstUniqChar(String s) {
        int[] arr = new int[26];
        int sin = Integer.MAX_VALUE;
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            if(arr[(int)a-97]==0){
                arr[(int)a-97]=i+1;
            }
            else{
                arr[(int)a-97]=-2;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>0){
                sin = Math.min(sin,arr[i]);
            }
        }
        if(sin!=Integer.MAX_VALUE){
            return sin-1;
        }
        return -1;
    }
}