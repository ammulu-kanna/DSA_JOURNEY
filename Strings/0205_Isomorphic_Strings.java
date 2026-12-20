class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character,Character> map=new HashMap<>();//to store key values
        HashSet<Character> used_elements=new HashSet<>();// to store used elements
        for (int i=0;i<s.length();i++){
            char a=s.charAt(i);
            char b=t.charAt(i);
            if(map.containsKey(a)){
                if(map.get(a)!=b){
                    return false;
                }
            }
            else{
                if(used_elements.contains(b)){
                    return false;
                }
                map.put(a,b);
                used_elements.add(b);
            }
        }
         return true;
    }
}