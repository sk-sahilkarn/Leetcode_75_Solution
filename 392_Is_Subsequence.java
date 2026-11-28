class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0, j = 0, count = 0;
        int n1 = s.length();
        int n2 = t.length();

        while(i<n1 && j<n2){
            if(s.charAt(i) == t.charAt(j)){
                count++;
                j++;
                i++;
            }
            else{
                j++;
            }

        }
        if(count==n1){
            return true;
        }
        else{
            return false;
        }
    }


}
