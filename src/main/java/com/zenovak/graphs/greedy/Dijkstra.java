package com.zenovak.graphs.greedy;

import java.util.Comparator;
import java.util.PriorityQueue;

public class Dijkstra {

    public static Integer[] distancesPriorityQueue(Graph graph, int source) {
        var adj = graph.getAdjacentList();
        if (adj.isEmpty())
            return new Integer[] {};

        var dist = new Integer[graph.getAdjacentList().size()];
        // where weight is cumulative and used as priority num (lower = highest prior)
        var minHeap = new PriorityQueue<Edge>(
                Comparator.comparing(Edge::weight)
        );

        dist[source] = 0;
        minHeap.add(new Edge(source, 0));

        while (!minHeap.isEmpty()) {
            var nodeDistance = minHeap.poll();
            var currentNode = adj.get(nodeDistance.target());
            if (nodeDistance.weight() > dist[nodeDistance.target()]) continue;

            for (Edge path : currentNode) {
                var newPathWeight = path.weight() + nodeDistance.weight();

                if (dist[path.target()] == null ||
                        dist[path.target()] > newPathWeight) {
                    dist[path.target()] = newPathWeight;
                    minHeap.add(new Edge(path.target(), newPathWeight));
                }
            }
        }

        return dist;
    }
}
