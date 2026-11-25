char* removeStars(char* s) {
    int n = strlen(s);
    int j=0;
    char *rs;
    rs=(char*)malloc(n+1*sizeof(char));

    for(int i = 0; i < n; i++){
        if(s[i]=='*'){
            j--;
            rs[j]=' ';
        }
        else{
            rs[j]=s[i];
            j++;
        }
    }
    printf("%d",n);
    rs[j]='\0';
  return rs;  
}
