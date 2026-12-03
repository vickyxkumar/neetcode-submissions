class Solution {
    class DisJointSet{
        List<Integer> parent = new ArrayList<>();
        List<Integer> rank = new ArrayList<>();
        public DisJointSet(int n){
            for(int i = 0; i <= n; i++){
                rank.add(0);
                parent.add(i);
            }
        }

        private int findParent(int u){
            int par = parent.get(u);
            if(par == u){
                return par;
            }

            int ulp = findParent(par);
            parent.set(u, ulp);
            return parent.get(u);

        }

        public boolean union(int  u, int v){
            int ulp_u = findParent(u);
            int ulp_v = findParent(v);

            if(ulp_u == ulp_v) return false;

            int rank_u = rank.get(u);
            int rank_v = rank.get(v);
            if(rank_u > rank_v){
                parent.set(ulp_v, ulp_u);
            }else if(rank_v > rank_u){
                parent.set(ulp_u, ulp_v);
            }else{
                parent.set(ulp_v, ulp_u);
                rank.set(ulp_u, rank_u + 1);
            }

            return true;
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        int nodes = edges.length;
        DisJointSet set = new DisJointSet(nodes);
        int ans [] = new int[2];
        for(int [] edge: edges){
            if(!set.union(edge[0], edge[1])){
                ans = edge;
            }
        }

        return ans;
    }
}
