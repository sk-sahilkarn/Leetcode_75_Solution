class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int l = flowerbed.length;
        int r=0;
        if(l==1 && flowerbed[0]==0){
            return true;
        }
        if(flowerbed[0]==0 && flowerbed[1]==0 && l==2 && n==2){
            return false;
        }
        if(flowerbed[0]==0 && flowerbed[1]==0 && l==2 && n==1){
            return true;
        }
        for(int i=0; i<l; i++){
            if(i!=0 && flowerbed[i]==0 && (i+1<l) && flowerbed[i+1]==0 && (i+2<l) && flowerbed[i+2]==0){
                flowerbed[i+1]=1;
                r++;
                i++;
            }
            else if(i==0 && flowerbed[i]==0 && (i+1<l) && flowerbed[i+1]==0){
               flowerbed[i]=1;
                r++;
            }
        }
        if(flowerbed[l-1]==0 && flowerbed[l-2]==0){
                r++;
            }
            System.out.print(r);
        if(r>=n){
            return true;
        }
        else{
            return false;
        }  
    }
}
