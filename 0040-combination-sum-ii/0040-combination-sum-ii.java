class Solution {
    public List<List<Integer>> combinationSum2(int[] cand, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(cand);
        back(res,new ArrayList<>(),0,target,cand);
        return res;
    }
    void back(List<List<Integer>> res,List<Integer> curr,int index,int target,int[] cand){
        if(target==0){
            res.add(new ArrayList<>(curr));
            return ;
        }
        for(int i=index;i<cand.length;i++){
            if(i>index&&cand[i]==cand[i-1]) continue;
            if(cand[i]>target) break;
            curr.add(cand[i]);
            back(res,curr,i+1,target-cand[i],cand);
            curr.remove(curr.size()-1);
        }
    }
}