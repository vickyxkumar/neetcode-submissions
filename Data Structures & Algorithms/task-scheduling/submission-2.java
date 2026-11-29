class Solution {
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        HashMap<Character, Integer> map = new HashMap<>();
        for (char task : tasks) {
            map.put(task, map.getOrDefault(task, 0) + 1);
        }
        int totalTask = tasks.length;
        map.forEach((key, value) -> { pq.add(value); });
        Queue<int[]> residue = new LinkedList<>();

        int len = 1;
        while (totalTask > 0) {
            if (!residue.isEmpty()) {
                int[] top = residue.peek();
                if (top[1] == len) {
                    pq.add(residue.poll()[0]);
                }
            }

            if (!pq.isEmpty()) {
                int count = pq.poll();
                if (count - 1 > 0) {
                    residue.add(new int[] {count - 1, len + n+1});
                }
                totalTask--;
            }

            len++;
        }

        return len-1;
    }
}
