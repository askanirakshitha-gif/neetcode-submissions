class Solution {
    public int[] twoSum(int[] nums, int target) {
         HashMap<Integer,Integer> map=new HashMap<>();
         for(int i=0;i<nums.length;i++){
            int num= nums[i];
int MoreNeeded = target - num;
 if(map.containsKey(MoreNeeded)){
return new int[]{map.get(MoreNeeded), i};
 }
map.put(num,i);
 
 }
 return new int[]{-1,-1};

    }
}
