class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int major =0;
        int ans = 0;
        for(int num : nums){
            map.put(num , map.getOrDefault(num,0) +1);
            if(map.get(num) > major){
                major = map.get(num);
                ans = num;
            }
       }
       
       return ans;
    }
}