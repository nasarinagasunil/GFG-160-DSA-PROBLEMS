class Solution {
    public static boolean areAnagrams(String s1, String s2) {
        // code here
        // if(s1.length() != s2.length())
        //     return false;
        
        // char charArray1[]=s1.toCharArray();
        // char charArray2[]=s2.toCharArray();
        // Arrays.sort(charArray1);
        // Arrays.sort(charArray2);
        
        // return Arrays.equals(charArray1,charArray2);
        
        
        // if(s1.length()!=s2.length()) return false;
        // HashMap<Character,Integer> s1Map=new HashMap<>();
        // for(char ch:s1.toCharArray()){
        //     s1Map.put(ch,s1Map.getOrDefault(ch,0)+1);
        // }
        // for(char ch:s2.toCharArray()){
        //     s1Map.put(ch,s1Map.getOrDefault(ch,0)-1);
        // }
        // for(var pair:s1Map.entrySet()){
        //     if(pair.getValue()!=0){
        //         return false;
        //     }
        // }
        // return true;
        
        
        if(s1.length()!=s2.length()) return false;
        int freq[]=new int[26];
        for(int i=0;i<s1.length();i++){
            freq[s1.charAt(i) - 'a']++;
        }
        for(int i=0;i<s2.length();i++){
            freq[s2.charAt(i) - 'a']--;
        }
        for(int count:freq){
            if(count!=0){
                return false;
            }
        }
        return true;
    }
}
