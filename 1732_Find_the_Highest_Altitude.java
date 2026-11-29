class Solution {
    public int largestAltitude(int[] gain) {

        int n = gain.length;
        int[] altitudes = new int[n+1];
        altitudes[0]=gain[0];
        int highest=0;

        for(int i=1; i<n; i++){
            altitudes[i] = altitudes[i-1] + gain[i];
        }
        for(int j=0; j<n; j++){
             if(highest<altitudes[j]){
                highest=altitudes[j];
            }
        }
   return highest; }
}