class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        int value=0;
        List<Integer> res=new ArrayList<>();
       HashMap<Integer,Integer>map=new HashMap<>();
       for(int num: nums){
         map.put(num,map.getOrDefault(num,0)+1);
       }
       List<Integer> majorityElement=new ArrayList<>();
       int threshold=nums.length/3;
       for(Map.Entry<Integer,Integer> entry: map.entrySet()){
        int element=entry.getKey();
        int count=entry.getValue();
        if(count>threshold){
            majorityElement.add(element);
        }
       }
        return majorityElement;
        
    }
}