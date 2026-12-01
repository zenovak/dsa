package com.zenovak;


import com.zenovak.graphs.greedy.Dijkstra;
import com.zenovak.graphs.greedy.Graph;

public class Main {
    public static void main(String[] args) {
        normalGraph();
        cyclicGraph();
    }

    private static void normalGraph() {
        System.out.println("Normal Graph");
        Graph graph = new Graph();

        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 8);
        graph.addEdge(1, 2, 3);
        graph.addEdge(1, 4, 6);
        graph.addEdge(2, 3, 2);
        graph.addEdge(3, 4, 10);

        var distance = Dijkstra.distancesPriorityQueue(graph, 0);
        printShortestPaths(distance);
    }

    private static void cyclicGraph() {
        System.out.println("Cyclic Graph");
        Graph graph = new Graph();

        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 8);
        graph.addEdge(1, 2, 3);
        graph.addEdge(1, 4, 6);
        graph.addEdge(1, 0, 4);
        graph.addEdge(2, 3, 2);
        graph.addEdge(2, 0, 8);
        graph.addEdge(2, 1, 3);
        graph.addEdge(3, 4, 10);
        graph.addEdge(3, 2, 2);
        graph.addEdge(4, 1, 6);
        graph.addEdge(4, 3, 10);

        var distance = Dijkstra.distancesPriorityQueue(graph, 0);
        printShortestPaths(distance);
    }

    private static void printShortestPaths(Integer[] distance) {
        for (int vertex = 0; vertex < distance.length; vertex++) {
            if (distance[vertex] == null) {
                System.out.println("Vertex " + vertex + ": No path");
            } else {
                System.out.println("Vertex " + vertex + ": " + distance[vertex]);
            }
        }
    }
}