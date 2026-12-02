class Solution {

    public void buildGraph(
        ArrayList<ArrayList<Integer>> graph, int numCourses, int[][] prerequisites) {
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < prerequisites.length; i++) {
            graph.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }
    }
    
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        buildGraph(graph, numCourses, prerequisites);

        // apply the toposort and have to detect the cycle
        int inorder[] = new int[numCourses];
        List<Integer> courses = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            for(int node : graph.get(i)){
                inorder[node]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if(inorder[i] == 0) queue.add(i);
        }
        
        int counter = 0;

        while(!queue.isEmpty()){
            int size = queue.size();
            while(size != 0){
                int node = queue.poll();
                courses.add(node);
                for(int nbg : graph.get(node)){
                    inorder[nbg]--;
                    if(inorder[nbg] == 0){
                        queue.add(nbg);
                    }
                }
                size--;
                counter++;
            }
        }
        return counter == numCourses ? courses.stream().mapToInt(i -> i).toArray() : new int[0];
    }
}
