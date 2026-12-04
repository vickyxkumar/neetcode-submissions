class Solution {
    public boolean dfs(List<List<Integer>> graph, int node, boolean isVisited[], int endPosition, int[] dis) {
        if (node == endPosition) {
            return true;
        }

        isVisited[node] = true;
        boolean isPossibleToReach = false;

        for (int nbg : graph.get(node)) {
            if (isVisited[nbg])
                continue;
            if(dis[node] + 1 <= dis[nbg]){
                dis[nbg] = dis[node] + 1;
                isPossibleToReach = dfs(graph, nbg, isVisited, endPosition, dis) || isPossibleToReach;
            }
        }

        isVisited[node] = false;

        return isPossibleToReach;
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        int vertex = wordList.size();
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < vertex; i++) {
            graph.add(new ArrayList<>());
        }

        HashMap<Integer, Set<String>> possibleStrings = new HashMap<>();
        for (int i = 0; i < vertex; i++) {
            Set<String> addingString = new HashSet<>();
            for (int j = 0; j < wordList.get(i).length(); j++) {
                StringBuilder node = new StringBuilder(wordList.get(i));
                node.setCharAt(j, '*');
                String newString = node.toString();
                // System.out.println(newString);
                for (int x = 0; x < i; x++) {
                    // get all the possible set of string at any index
                    Set<String> strings = possibleStrings.get(x);
                    if (strings != null && strings.contains(newString)) {
                        graph.get(i).add(x);
                        graph.get(x).add(i);
                    }
                }
                addingString.add(newString);
            }
            possibleStrings.put(i, addingString);
        }

        // for(int i = 0; i< vertex; i++){
        //     System.out.println(graph.get(i).toString());
        // }

        int startIdx = -1;

        for (int j = 0; j < beginWord.length(); j++) {
            StringBuilder beginWordBuilder = new StringBuilder(beginWord);
            beginWordBuilder.setCharAt(j, '*');
            String newString = beginWordBuilder.toString();
            for (int x = 0; x < vertex; x++) {
                // get all the possible set of string at any index
                Set<String> strings = possibleStrings.get(x);
                if (strings != null && strings.contains(newString)) {
                    startIdx = x;
                    break;
                }
            }
        }

        if (startIdx == -1)
            return 0;

        int endWordIdx = -1;
        for(int i = 0; i < wordList.size(); i++){
            if(wordList.get(i).equals(endWord)){
                endWordIdx = i;
                break;
            }
        }

        if(endWordIdx == -1) return 0;

        int dis[] = new int[vertex];
        Arrays.fill(dis, Integer.MAX_VALUE);
        dis[startIdx] = beginWord.equals(wordList.get(startIdx)) ? 0 : 1;
        boolean[] isVisited = new boolean[vertex];

        boolean isPath = dfs(graph, startIdx, isVisited, endWordIdx, dis);

        return !isPath ? 0 : dis[endWordIdx]+1;
    }
}
