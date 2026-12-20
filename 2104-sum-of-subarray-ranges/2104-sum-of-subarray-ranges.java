class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;

        for (int i = 0;i < nums.length;i++){
            int mn = nums[i], mx = nums[i];

            for (int j = i + 1;j < nums.length;j++){
                if (nums[j] < mn) mn = nums[j];
                if (nums[j] > mx) mx = nums[j];

                sum += (mx - mn);
            }
        }

        return sum;
    }
}