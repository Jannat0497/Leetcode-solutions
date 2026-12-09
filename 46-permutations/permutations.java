class Solution {
    List<List<Integer>> res= new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        backtrack(nums,new ArrayList<>(),new boolean[nums.length]);
        return res;
    }
    public void backtrack(int[] nums,ArrayList<Integer> curr,boolean[] visit ){
        if(curr.size()==nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(visit[i]) continue;
            visit[i]=true;
            curr.add(nums[i]);
            backtrack(nums,curr,visit);
            curr.remove(curr.size()-1);
            visit[i]=false;
        }
    }
}