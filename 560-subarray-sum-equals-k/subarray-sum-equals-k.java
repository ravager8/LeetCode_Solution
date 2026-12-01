class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int ans = 0;

        for(int i=0;i<n;i++){
            int sum = nums[i];
            for(int j=i+1;j<n;j++){
                if(sum==k) ans++;
                sum+=nums[j];
            }

            if(sum==k) ans++;
        }

        return ans;
    }
}