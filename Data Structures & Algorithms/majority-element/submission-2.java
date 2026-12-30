class Solution {
    public int majorityElement(int[] nums) {
         int threshold = nums.length / 2;
        HashMap<Integer, Integer> frequencies = new HashMap<>();
 
        for (int value : nums) {
            int updatedFrequency = frequencies.getOrDefault(value, 0) + 1;
            frequencies.put(value, updatedFrequency);
 
            // Once a count crosses the threshold, it stays above it.
            if (updatedFrequency > threshold) {
                return value;
            }
        }
 
        return -1;
    }
}