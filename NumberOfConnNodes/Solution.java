package NumberOfConnNodes;

import java.util.*;

public class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adj=new ArrayList<>();
        boolean[] visit= new boolean[n];
        for(int i=0; i<n ;i++){
            adj.add(new ArrayList<>());

        }
        for(int[] edg: edges){
            adj.get(edg[0]).add(edg[1]);
            adj.get(edg[1]).add(edg[0]);
        }

        int res=0;
        for(int node=0; node<n;node++){
            if(!visit[node]){
                dfs(adj,visit,node);
                res++;

            }
        }
        return res;
    }
    void dfs(List<List<Integer>> adj, boolean[] visit, int node){
        visit[node]=true;
        for(int nei: adj.get(node)){
            if(!visit[nei]){
                dfs(adj,visit,nei);
            }
        }
    }
}
