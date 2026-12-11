class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       HashMap<Integer,Integer> hp = new HashMap<>(); 
       for(int i = 0 ; i< nums.length ; i++){
        hp.put(nums[i] , hp.getOrDefault(nums[i],0)+1);
       }
       ArrayList<Integer> list = new ArrayList<>(hp.keySet());
       Collections.sort(list,(a,b) -> hp.get(b) - hp.get(a));
       int[] ans  = new int[k];
       for(int i = 0 ; i<k ;i++){
        ans[i] = list.get(i);
       }
       return ans;       
    }
}
