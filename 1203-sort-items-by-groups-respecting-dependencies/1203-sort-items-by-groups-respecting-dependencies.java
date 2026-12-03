
class Solution {

    private List<Integer> topoSort(
        Map<Integer, List<Integer>> adj, int[] indegree) {

        Queue<Integer> que = new LinkedList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                que.add(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!que.isEmpty()) {
            int curr = que.remove();
            result.add(curr);

            for (int v : adj.get(curr)) {
                indegree[v]--;

                if (indegree[v] == 0) {
                    que.add(v);
                }
            }
        }

        return result.size() == indegree.length
            ? result : new ArrayList<>();
    }

    public int[] sortItems(
        int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign a unique group to every ungrouped item
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Item graph
        Map<Integer, List<Integer>> itemGraph = new HashMap<>();
        int[] itemIndegree = new int[n];

        for (int i = 0; i < n; i++) {
            itemGraph.put(i, new ArrayList<>());
        }

        // Group graph
        Map<Integer, List<Integer>> groupGraph = new HashMap<>();
        int[] groupIndegree = new int[m];

        for (int i = 0; i < m; i++) {
            groupGraph.put(i, new ArrayList<>());
        }

        // Prevent duplicate group edges
        Set<String> seen = new HashSet<>();

        // Build both graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item dependency
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                // Group dependency
                if (group[i] != group[prev]) {

                    int prevGroup = group[prev];
                    int currGroup = group[i];

                    String edge = prevGroup + "," + currGroup;

                    if (seen.add(edge)) {
                        groupGraph.get(prevGroup).add(currGroup);
                        groupIndegree[currGroup]++;
                    }
                }
            }
        }

        // Topological sorting
        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree);

        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree);

        // If either graph contains a cycle
        if (itemOrder.isEmpty() || groupOrder.isEmpty()) {
            return new int[0];
        }

        // Group items according to item topological order
        Map<Integer, List<Integer>> groupToItemsInOrder =
            new HashMap<>();

        for (int item : itemOrder) {
            int itemGroup = group[item];

            groupToItemsInOrder
                .computeIfAbsent(itemGroup, k -> new ArrayList<>())
                .add(item);
        }

        // Construct final answer using group order
        List<Integer> answerList = new ArrayList<>();

        for (int groupIndex : groupOrder) {
            answerList.addAll(
                groupToItemsInOrder.getOrDefault(
                    groupIndex, new ArrayList<>()
                )
            );
        }

        return answerList.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}