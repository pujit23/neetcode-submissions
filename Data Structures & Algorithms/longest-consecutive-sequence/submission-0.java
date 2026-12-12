class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if(n==0){
            return 0;
        }
        Set<Integer>seq = new HashSet<>();
        for(int i = 0 ; i<n ; i++){
            seq.add(nums[i]);
        }
        int longest_seq = 0;
        for(int num:seq){
            if(!seq.contains(num-1)){
                int current_num = num;
                int current_streak = 1;
            
            while(seq.contains(current_num+1)){
                current_num++;
                current_streak++;
            }
            longest_seq  = Math.max(longest_seq,current_streak);
        }
        }
        return longest_seq;
    }
}
