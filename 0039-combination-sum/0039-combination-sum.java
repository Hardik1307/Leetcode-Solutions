class Solution {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        backtrack(0, candidates, target, curr, res);

        return res;
    }

    public void backtrack(int index, int[] candidates, int target,
                          List<Integer> curr,
                          List<List<Integer>> res) {
        if (target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }
        for (int i = index; i < candidates.length; i++) {

            if (candidates[i] > target) {
                continue;
            }

            curr.add(candidates[i]);

            backtrack(i, candidates, target - candidates[i], curr, res);

            curr.remove(curr.size() - 1);
        }
    }
}