class Solution {


     private void recursivePermute(int[] nums,List<List<Integer>> ans, List<Integer> ls, boolean[] freq){
        if(ls.size()==nums.length){
            ans.add(new ArrayList<>(ls));
            return;
        }

        for(int i=0; i<nums.length; i++){
            if(!freq[i]){
                freq[i] = true;
                ls.add(nums[i]);
                recursivePermute(nums,ans,ls,freq);
                ls.remove(ls.size()-1);
                freq[i]=false;
            }
        }
    }



    public List<List<Integer>> permute(int[] nums) {
        
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ls = new ArrayList<>();

        boolean[] freq = new boolean[nums.length];
        recursivePermute(nums,ans,ls,freq);
        return ans;
    }
}
