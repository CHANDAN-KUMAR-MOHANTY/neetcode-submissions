class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int x=nums[i];
            map.put(x,i);

        }
        int j=-1;
        for(int i =0;i<nums.length;i++){
            int x=nums[i];
            int y=target-x;
            if(map.containsKey(y) && map.get(y)!=i){
                j=map.get(y);
                return new int[]{i,j};
            }
        }
        return new int[]{j};
    }
}
