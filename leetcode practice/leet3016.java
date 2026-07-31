class Solution {
    public int minimumPushes(String word) {
        HashMap<Character,Integer>hm=new HashMap();
        int a=1;
       
        for(int i=0;i<word.length();i++){
           hm.put(word.charAt(i),hm.getOrDefault(word.charAt(i),0)+1);
        }
        int size=hm.size();
        Integer arr[]=new Integer[size];
        int z=0;
        StringBuffer d= new StringBuffer();
        for(char key:hm.keySet()){
            arr[z]=hm.get(key);
            d.append(key);
            z++;
        }
        Arrays.sort(arr, Collections.reverseOrder());
        char carr[]=new char[size];
        int m=0;
        for(int x=0;x<arr.length;x++){
            for(int j=0;j<d.length();j++){
                if(hm.get(d.charAt(j)).equals(arr[x])){
                    carr[x]=d.charAt(j);
                    d.deleteCharAt(j);
                    break;
                }
            }
        }
        int add=1;
        HashMap<Character,Integer> pm = new HashMap();
        int count=0;
        for(int i=0;i<carr.length;i++){
            if(i!=0&&i%8==0)add++;
            pm.put(carr[i],add);
        }
        for(int i=0;i<word.length();i++){
            int c=pm.get(word.charAt(i));
            count+=c;
        }
        //now i get the array or char that is sorted by their occurence which is in desc order
        return count;
        
        

    }
}