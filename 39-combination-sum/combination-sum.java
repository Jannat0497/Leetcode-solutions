class Solution {
    List<List<Integer>> res= new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        backtrack(new ArrayList<>(),candidates,target,0);
        return res;
    }
    public void backtrack(ArrayList<Integer> curr,int[] c, int target,int i){
        if(target==0){
            res.add(new ArrayList<>(curr));
            return;
        }
        
        for(int j=i;j<c.length;j++){
            if(c[j]>target) continue;
            curr.add(c[j]);
            backtrack(curr,c,target-c[j],j);
            curr.remove(curr.size()-1);
        }
    }
}