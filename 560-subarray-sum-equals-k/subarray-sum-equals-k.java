class Solution {
    public int subarraySum(int[] nums, int k) {
        // k = sum of subarray
        // so if store prefix sum, and we are at a element nums[i]

        // map with key as sum and value as num of times that sum occured till know
        HashMap<Integer,Integer> mp = new HashMap<>();
        mp.put(0,1);
        int preSum = 0;
        int ans = 0;

        for(int i=0;i<nums.length;i++){
            preSum += nums[i];
            int search = preSum-k;
            if(mp.containsKey(search)){
                ans += mp.get(search);
            }
            mp.put(preSum,mp.getOrDefault(preSum,0)+1);
        }

        return ans;
    }
}


// pre[0] = 0;   
// pre[1] = 1;
//pre[2] = 3;
// 4
//6 
//7
// 0-2 = -2
// 1-2 = -1
// 2-2 = 0
// 3-2 = 1