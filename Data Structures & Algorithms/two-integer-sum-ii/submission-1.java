class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<numbers.length;i++){
            map.put(numbers[i],i);
        }
        int nas=0;
        for(int i=0;i<numbers.length;i++){
            int x=numbers[i];
            int y=target-x;
            if(map.containsKey(y) && i<map.get(y)){
                int j=map.get(y);
                return new int[]{i+1,j+1};
            }
        }
        return new int[]{nas};
    }
}
