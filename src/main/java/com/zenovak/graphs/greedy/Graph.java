package com.zenovak.graphs.greedy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Graph {

    private final HashMap<Integer, List<Edge>> adjacentList = new HashMap<>();

    public void addEdge(int source, int target, int weight) {
        adjacentList.computeIfAbsent(source, k -> new ArrayList<>())
                .add(new Edge(target, weight));
        adjacentList.computeIfAbsent(target, k -> new ArrayList<>());

        adjacentList.get(source).add(new Edge(target, weight));
    }

    public HashMap<Integer, List<Edge>> getAdjacentList() {
        return adjacentList;
    }
}