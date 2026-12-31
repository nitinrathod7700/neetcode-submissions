class Solution {
    public List<Integer> majorityElement(int[] nums) {
         List<Integer> ls = new ArrayList<>();
        Map<Integer,Integer> mp = new HashMap<>();

        for(int value : nums){
            int elements = mp.getOrDefault(value, 0) + 1;
            mp.put(value,elements);
        }

        for(Map.Entry<Integer,Integer> entry : mp.entrySet()){
            if(entry.getValue() > nums.length/3){
                ls.add(entry.getKey());
            }
        }

        return ls;
    }
}