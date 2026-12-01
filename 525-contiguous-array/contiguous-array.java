class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        int ans = 0;
        int preSum = 0;
        mp.put(0,-1);

        for(int i=0;i<nums.length;i++){
            preSum += nums[i] == 0 ? -1 : 1;

            if(preSum==0){
                ans = i+1;
            }else if(mp.containsKey(preSum)){
                ans = Math.max(ans,i-mp.get(preSum));
            }else {
                mp.put(preSum,i);
            }
        }

        return ans;
    }
}