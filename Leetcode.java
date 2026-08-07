public class Leetcode {
    int arr[][] = { { 1, 1, 0, 0, 1, 1, 0 }, { 1, 1, 1, 1, 1, 0, 0 }, { 0, 1, 1, 0, 0, 1, 0 }, { 0, 1, 0, 1, 1, 1, 0 },
            { 1, 1, 0, 1, 1, 0, 0 }, { 1, 0, 1, 1, 0, 1, 0 }, { 0, 0, 0, 0, 0, 0, 1 } };

    boolean are(int src, int dest) {
        if (arr[src][dest] == 1) {
            return true;
        }
        
        boolean reached[] = new boolean[7];
        reached[src] = true;
        for (int i = 0; i < arr.length; i++) {
            if (arr[src][i] == 1) { 
                if(expand( reached, i, dest)){
                    return true;
                }
            }
        }
        return reached[dest];
    }

    boolean expand(boolean reached[],int src,int dest){
        if(arr[src][dest]==1){
            return true;
        }
        if(reached[src]){
            return false;
        }
        reached[src]=true;
        for (int i = 0; i < reached.length; i++) {
            if(arr[src][i]==1&&reached[i]==false){
                if(expand( reached, i, dest)){
                    return true;
                }
            }
        }
        return false;
    }


    boolean arec(int src, int dest) {
        boolean[] visited = new boolean[7];
        return dfs(src, dest, visited);
    }

    boolean dfs(int src, int dest, boolean[] visited) {
        if (src == dest) {
            return true;
        }
        visited[src] = true;
        for (int i = 0; i < arr.length; i++) {
            if (arr[src][i] == 1 && !visited[i]) {
                if (dfs(i, dest, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        // System.out.println(new Leetcode().are(6, 1));
        // System.out.println(new Leetcode().arec(5, 1));
        
    }
}
