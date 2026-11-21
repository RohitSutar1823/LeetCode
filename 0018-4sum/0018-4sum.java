class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {

            } else {
                for (int j = i + 1; j < n - 2; j++) {
                    if (j > i+1 && nums[j] == nums[j - 1]) {

                    } else {
                        int left = j + 1;
                        int right = n - 1;
                        while (left < right) {
                            long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];
                            if (sum == target) {
                                List<Integer> quadruplet = new ArrayList<>();
                                quadruplet.add(nums[i]);
                                quadruplet.add(nums[j]);
                                quadruplet.add(nums[left]);
                                quadruplet.add(nums[right]);
                                ans.add(quadruplet);
                                left++;
                                right--;
                                while (left < right && nums[left] == nums[left - 1]) {
                                    left++;
                                }
                                while (left < right && nums[right] == nums[right + 1]) {
                                    right--;
                                }
                            } else if (sum > target) {
                                right--;
                            } else if (sum < target) {
                                left++;
                            }

                        }
                    }
                }
            }
        }

        return ans;
    }
}