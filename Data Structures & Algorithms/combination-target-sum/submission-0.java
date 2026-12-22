class Solution {

        List<List<Integer>> ans = new ArrayList<>();

            public List<List<Integer>> combinationSum(int[] candidates, int target) {
                    backtrack(0, candidates, target, new ArrayList<>());
                            return ans;
                                }

                                    private void backtrack(int start, int[] candidates, int target, List<Integer> curr) {

                                            if (target == 0) {
                                                        ans.add(new ArrayList<>(curr));
                                                                    return;
                                                                            }

                                                                                    if (target < 0)
                                                                                                return;

                                                                                                        for (int i = start; i < candidates.length; i++) {

                                                                                                                    curr.add(candidates[i]);

                                                                                                                                // i, not i + 1 because we can reuse the same element
                                                                                                                                            backtrack(i, candidates, target - candidates[i], curr);

                                                                                                                                                        curr.remove(curr.size() - 1);
                                                                                                                                                                }
                                                                                                                                                                    }
                                                                                                                                                                    }

