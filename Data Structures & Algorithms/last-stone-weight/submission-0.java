class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int el : stones) pq.add(el);
        while (pq.size() > 1) {
            int a = pq.poll();
            int b = pq.poll();
            if (a == b)
                continue;
            else {
                pq.add(Math.abs(a - b));
            }
        }
        if (pq.size() == 0)
            return 0;
        return pq.poll();
    }
}