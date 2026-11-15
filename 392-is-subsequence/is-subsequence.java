class Solution {
    public boolean isSubsequence(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(n==0){
            return true;
        }
        if(n!=0 && m==0){
            return false;
        }
        int i=0;
        for(int j=0;j<m && i<n;j++){
                if(s.charAt(i)==t.charAt(j)){
                    i++;
                }
        }
        return i==n;
    }
}