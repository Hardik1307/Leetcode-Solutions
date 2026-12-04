class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        sub(res,0,new ArrayList<>(),nums);
        return res;
    }
    void sub(List<List<Integer>> res,int index,List<Integer> curr,int[] nums){
        res.add(new ArrayList<>(curr));
        for(int i=index;i<nums.length;i++){
            if(i>index&&nums[i]==nums[i-1]) continue;
            curr.add(nums[i]);
            sub(res,i+1,curr,nums);
            curr.remove(curr.size()-1);

        }
    }
}