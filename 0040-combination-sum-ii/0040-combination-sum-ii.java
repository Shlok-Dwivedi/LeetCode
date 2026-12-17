class Solution {
    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        // 1. Sort to bring duplicates together and allow early pruning
        Arrays.sort(candidates);
        helper(candidates, target, 0, new ArrayList<>());
        return result;
    }

    private void helper(int[] candidates, int remaining, int start, List<Integer> current) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            // Early pruning: since array is sorted, no subsequent number can fit
            if (candidates[i] > remaining) {
                break;
            }

            // 2. Skip duplicates at the same decision level
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            // Choose
            current.add(candidates[i]);

            // 3. Explore (pass 'i + 1' because each element can only be used once)
            helper(candidates, remaining - candidates[i], i + 1, current);

            // Unchoose (backtrack)
            current.remove(current.size() - 1);
        }
    }
}