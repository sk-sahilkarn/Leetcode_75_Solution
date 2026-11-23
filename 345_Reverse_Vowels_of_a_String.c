char* reverseVowels(char* s) {
    int n=strlen(s);
    int j=0;
 
    int temp[n];


        for(int i=0; i<n; i++){
            if(s[i]=='A' || s[i]=='E' || s[i]=='I' || s[i]=='O' || s[i]=='U' || s[i]=='a' || s[i]=='e' || s[i]=='i' || s[i]=='o' || s[i]=='u' ){
                
                temp[j]=s[i];
                j++;
            }
        }
        j--;
        for(int i=0; i<n; i++){
             if(s[i]=='A' || s[i]=='E' || s[i]=='I' || s[i]=='O' || s[i]=='U' || s[i]=='a' || s[i]=='e' || s[i]=='i' || s[i]=='o' || s[i]=='u' ){
                s[i]=temp[j];
                j--;


        }
        }

        return s;
}
    
