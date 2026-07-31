class Solution {
    public String smallestPalindrome(String s) {
      char chararr[]=new char[s.length()]; 
      int freqarr[]=new int[26];
       int len=s.length();
       if(len==1)return s;
      for(int i=0;i<s.length();i++){
        char a=s.charAt(i);
        freqarr[a-'a']++;
      }
     
      int mid=(len+1)/2;
      int start=0;
      int end=len-1;
      for(int i=0;i<freqarr.length;i++){
            while(freqarr[i]>0){
                 char b=(char)('a'+i);
                if(freqarr[i]==1){
                    chararr[mid-1]=b;
                    freqarr[i]--;
                }else{
                    chararr[start]=b;
                     chararr[end]=b;
                     start++;
                     end--;
                     freqarr[i]-=2;
                }
            }
      }
      String p="";
      for(int j=0;j<chararr.length;j++){
            p=p+chararr[j];
      }
      return  p;
    }
    
}
thia is good approch but time limit is exeeded