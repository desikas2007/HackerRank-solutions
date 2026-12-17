class Solution {
    public List<List<Integer>> combinationSum(int[] c, int t) {
        List<List<Integer>> ans = new ArrayList<>();
        dfs(0, t, c, new ArrayList<>(), ans);
        return ans;
    }

    void dfs(int i, int t, int[] c, List<Integer> p, List<List<Integer>> ans) {
        if (t == 0) { ans.add(new ArrayList<>(p)); return; }
        if (i == c.length || t < 0) return;
        p.add(c[i]);
        dfs(i, t - c[i], c, p, ans);
        p.remove(p.size() - 1);
        dfs(i + 1, t, c, p, ans);
    }
}
