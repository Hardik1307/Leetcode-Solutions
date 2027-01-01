class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        sub(nums,res,new ArrayList<Integer>(),0);
        return res;
    }
    public void sub(int[] nums,List<List<Integer>> res,List<Integer> ans,int i){
        if(i==nums.length){
            res.add(new ArrayList<Integer>(ans));
            return ;
        }
        ans.add(nums[i]);
        sub(nums,res,ans,i+1);
        ans.remove(ans.size()-1);
        sub(nums,res,ans,i+1);
    }
}