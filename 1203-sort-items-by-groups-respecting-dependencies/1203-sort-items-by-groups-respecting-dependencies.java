class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        int totalGroups = m;
        List<Integer>[] groupGraph = new ArrayList[totalGroups];
        List<Integer>[] itemGraph = new ArrayList[n];
        for (int i = 0; i < totalGroups; i++) {
            groupGraph[i] = new ArrayList<>();
        }
        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }
        int[] groupIndegree = new int[totalGroups];
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                if (group[prev] == group[i]) {
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }
        List<Integer>[] groupItems = new ArrayList[totalGroups];
        for (int i = 0; i < totalGroups; i++) {
            groupItems[i] = new ArrayList<>();
        }
        for (int i = 0; i < n; i++) {
            groupItems[group[i]].add(i);
        }
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, totalGroups);
        if (groupOrder.size() != totalGroups) {
            return new int[0];
        }
        List<Integer> result = new ArrayList<>();
        for (int g : groupOrder) {
            List<Integer> items = groupItems[g];
            List<Integer> sortedItems =
                topoSortItems(itemGraph, itemIndegree, items);
            if (sortedItems.size() != items.size()) {
                return new int[0];
            }

            result.addAll(sortedItems);
        }
        int[] answer = new int[n];
        for (int i = 0; i < n; i++) {
            answer[i] = result.get(i);
        }
        return answer;
    }
    private List<Integer> topoSort(
        List<Integer>[] graph, int[] indegree, int size) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph[node]) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
    private List<Integer> topoSortItems(
        List<Integer>[] graph, int[] indegree, List<Integer> items) {
        Queue<Integer> queue = new LinkedList<>();
        for (int item : items) {
            if (indegree[item] == 0) {
                queue.offer(item);
            }
        }
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph[node]) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}