import java.util.ArrayList;
import java.util.List;

public class DFS {
    static void dfs(int node, List<List<Integer>> list, boolean[] visited, List<Integer> temp){
        visited[node] = true;
        temp.add(node);
        // node is nothing but index of the list, so we can get the neighbors of the node from the list
        for(int i=0;i<list.get(node).size();i++){
            int neighbor = list.get(node).get(i);
            if(!visited[neighbor]){
                dfs(neighbor,list,visited,temp);
            }
        }
    }
    static List<List<Integer>> solveDFS(List<List<Integer>> list, boolean[] visited){
        
        List<List<Integer>> result = new ArrayList<>();
        for(int i=0;i<list.size();i++){
            if(!visited[i]){
                List<Integer> temp = new ArrayList<>();
                dfs(i,list,visited,temp);
                result.add(temp);
            }
        }
        return result;


    }
    public static void main(String[] args) {
        // adjacency list
        List<List<Integer>> list=new ArrayList<>();
        // 0,1,2
        // 0 -> 1,2
        // 1 -> 0,2
        // 2 -> 0,1
        List<Integer> list0=new ArrayList<>();
        list0.add(1);
        list0.add(2);
        List<Integer> list1=new ArrayList<>();
        list1.add(0);
        list1.add(2);
        List<Integer> list2=new ArrayList<>();
        list2.add(0);
        list2.add(1);
        list.add(list0);
        list.add(list1);
        list.add(list2);  
        
        boolean[] visited = new boolean[list.size()];

       
        // create an object of DFS class
        List<List<Integer>> result = solveDFS(list,visited);
        System.out.println("DFS Traversal: " + result);


    }
}
