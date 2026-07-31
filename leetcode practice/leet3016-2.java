class Solution {
    public int minimumPushes(String s) {
        int frearr[]=new int[26];
        for(int i=0;i<s.length();i++){
            frearr[s.charAt(i)-'a']++;
        }
        // now i have both freq array and hashmap contaning fred and hashmap contaning freq identity
        //now i sort freq array;
         Arrays.sort(frearr);
         int add=1;
         int count=0;
         int sum=0;
         for(int i=frearr.length-1;i>=0;i--){
                if(count!=0 && count%8==0)add++;
                if(frearr[i]>0){
                    int a=frearr[i]*add;
                    sum+=a;
                    count++;
                }
         }
    return sum;

    }
}