class Solution {
    public void buildGraph(int n, List<List<int[]>> graph, int[][] flights){
        for(int i= 0; i< n; i++){
            graph.add(new ArrayList<>());
        }

        for(int [] flight: flights){
            int src = flight[0], dest = flight[1], cost = flight[2];
            graph.get(src).add(new int[]{dest, cost});
        }
    }
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // List<List<int[]>> graph = new ArrayList<>();
        // buildGraph(n, graph, flights);
        int[] originalCost= new int[n];
        Arrays.fill(originalCost, Integer.MAX_VALUE);

        originalCost[src] = 0;

        for(int i = 0; i<= k; i++){
            int tempCost [] =  Arrays.copyOf(originalCost, n);
            for(int j = 0; j< flights.length; j++){
                int currSrc = flights[j][0], currDes = flights[j][1], cost = flights[j][2];
                if(originalCost[currSrc] == Integer.MAX_VALUE) continue;
                if(originalCost[currSrc] + cost < tempCost[currDes]){
                    tempCost[currDes] = cost + originalCost[currSrc]; 
                }
            }
            originalCost = tempCost;
        }

        return originalCost[dst] == Integer.MAX_VALUE ? -1 : originalCost[dst];
    }
}
