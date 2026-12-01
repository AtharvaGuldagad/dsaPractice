package CourseScheduler2;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    List<Integer> op=new ArrayList<>();
    int[] indegree;
    List<List<Integer>>adj;
    public int[] findOrder(int numCourses, int[][] prereq) {
        adj=new ArrayList<>();
        for(int i=0;i<numCourses; i++){
            adj.add(new ArrayList<>());

        }
        indegree=new int[numCourses];
        for(int[]pre: prereq){
            indegree[pre[0]]++;
            adj.get(pre[1]).add(pre[0]);
        }
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0){
                dfs(i);
            }
        }
        if(op.size()!=numCourses) return new int[0];
        int[]res=new int[op.size()];
        for(int i=0; i<op.size();i++){
            res[i]=op.get(i);
        }
        return res;
    }

    void dfs(int node){
        op.add(node);
        indegree[node]--;
        for(int nei: adj.get(node)){
            indegree[nei]--;
            if(indegree[nei]==0) dfs(nei);
        }
    }
}

