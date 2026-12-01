class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        helper(ans,graph,path,0);
        return ans;
    }

    private void helper(List<List<Integer>> ans, int[][] graph, List<Integer> path, int idx) {
        path.add(idx);

        if(idx == graph.length - 1) {
            ans.add(new ArrayList<>(path));
            path.remove(path.size()-1);
            return;
        }

        
        for(int num : graph[idx]) {
            helper(ans,graph,path,num);
        }
        path.remove(path.size()-1);
    } 
}