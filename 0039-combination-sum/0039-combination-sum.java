class Solution {
    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        helper(candidates, target, 0, new ArrayList<>());
        return result;
    }

    private void helper(int[] candidates, int remaining, int start, List<Integer> current) {
        //Found a valid combination
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        //Overshot the target
        if (remaining < 0) {
            return;
        }

        // Explore candidates
        for (int i = start; i < candidates.length; i++) {
            // 1. Choose
            current.add(candidates[i]);

            // 2. Explore (pass 'i' instead of 'i + 1' because the same number can be reused)
            helper(candidates, remaining - candidates[i], i, current);

            // 3. Unchoose (backtrack)
            current.remove(current.size() - 1);
        }
    }
}