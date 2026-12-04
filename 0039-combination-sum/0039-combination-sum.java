class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        back(res,new ArrayList<>(),0,target,candidates);
        return res;
    }
    void back(List<List<Integer>> res,List<Integer> curr,int index,int target,int[] candidates){
        if(target==0){
            res.add(new ArrayList<>(curr));
            return ;
        }
        for(int i=index;i<candidates.length;i++){
            if(target<candidates[i]) continue;
            curr.add(candidates[i]);
            back(res,curr,i,target-candidates[i],candidates);
            curr.remove(curr.size()-1);
        }

    }
    
}