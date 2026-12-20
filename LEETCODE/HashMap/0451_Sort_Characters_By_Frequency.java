class Solution {
    public String frequencySort(String s) {
    HashMap<Character,Integer> map=new HashMap<>();
    for(char c:s.toCharArray()){
        map.put(c,map.getOrDefault(c,0)+1);
    }
    List<Map.Entry<Character,Integer>> list=new ArrayList<>(map.entrySet());
    list.sort((a,b)->b.getValue()-a.getValue());
    StringBuilder sb=new StringBuilder();
    for(Map.Entry<Character,Integer> entry:list){
        char character=entry.getKey();
        int frequency=entry.getValue();
        for(int i=0;i<frequency;i++){
            sb.append(character);
        }
    }

    return sb.toString();
    }
}