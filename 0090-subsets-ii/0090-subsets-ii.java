// Need Revesion 
class Solution {
    public void getSubsets(   int[] nums,  List<Integer> ans, int start, List<List<Integer>> result ) {
        result.add(new ArrayList<>(ans));
        for (int i = start; i < nums.length; i++) {
            // Skip duplicate elements
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }
            ans.add(nums[i]);
            getSubsets(nums, ans, i + 1, result);
            ans.remove(ans.size() - 1);
        }
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        Arrays.sort(nums);
        getSubsets(nums, ans, 0, result);
        return result;
    }
}
