class Solution {
    List<List<Integer>> list= new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        backtrack(nums,0,new ArrayList<>());
        return list;
    }
    public void backtrack(int[] nums,int i, ArrayList<Integer> curr){
        list.add(new ArrayList<>(curr));
        for(int j=i;j<nums.length;j++){
            curr.add(nums[j]);
            backtrack(nums,j+1,curr);
            curr.remove(curr.size()-1);
        }
    }
}