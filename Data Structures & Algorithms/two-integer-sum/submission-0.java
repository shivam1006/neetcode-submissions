class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] sum = new int[2];
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i < nums.length; i++){
            int sno = target - nums[i];
            if(map.containsKey(sno)){
                sum[0] = map.get(sno);
                sum[1] = i;
                break;
            }
            map.put(nums[i], i);
        }
        System.out.println("[" + sum[0]+","+sum[1]+"]");
        return sum;
    }
}
