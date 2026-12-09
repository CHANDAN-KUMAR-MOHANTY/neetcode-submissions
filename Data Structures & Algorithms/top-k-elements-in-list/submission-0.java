class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int x:nums){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        int c[]=new int[k];
        
        for(int j=0;j<k;j++){
        int max=0;
        int val=0;
        for(int i=0;i<nums.length;i++){
            
            int freq=map.get(nums[i]);
            if(max<=freq){
                max=freq;
                val=nums[i];
            }
        }
        c[j]=val;
        map.put(val,0);

        }
        return c;
    }
}
