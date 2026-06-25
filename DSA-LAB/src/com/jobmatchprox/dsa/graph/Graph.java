package com.jobmatchprox.dsa.graph;

import com.jobmatchprox.model.Candidate;
import com.jobmatchprox.model.Job;
import com.jobmatchprox.model.Skill;

import java.util.*;


public class Graph {

    public enum VertexType {
        CANDIDATE, SKILL, JOB
    }

    public static class Vertex {
        private final String id;
        private final String name;
        private final VertexType type;
        private final Object payload; 
        public Vertex(String id, String name, VertexType type, Object payload) {
            this.id = id;
            this.name = name;
            this.type = type;
            this.payload = payload;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public VertexType getType() { return type; }
        public Object getPayload() { return payload; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Vertex vertex = (Vertex) o;
            return id.equals(vertex.id) && type == vertex.type;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, type);
        }

        @Override
        public String toString() {
            return String.format("[%s] %s (%s)", type, name, id);
        }
    }

    public static class Edge {
        private final Vertex source;
        private final Vertex destination;
        private final double weight;

        public Edge(Vertex source, Vertex destination, double weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }

        public Vertex getSource() { return source; }
        public Vertex getDestination() { return destination; }
        public double getWeight() { return weight; }

        @Override
        public String toString() {
            return String.format("%s --(%.1f)--> %s", source.name, weight, destination.name);
        }
    }

    private final Map<Vertex, List<Edge>> adjacencyList;

    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    public void addVertex(Vertex vertex) {
        adjacencyList.putIfAbsent(vertex, new ArrayList<>());
    }

    
    public void addEdge(Vertex v1, Vertex v2, double weight) {
        addVertex(v1);
        addVertex(v2);
        adjacencyList.get(v1).add(new Edge(v1, v2, weight));
        adjacencyList.get(v2).add(new Edge(v2, v1, weight));
    }

    public Map<Vertex, List<Edge>> getAdjacencyList() {
        return adjacencyList;
    }

   
    public void bfs(Vertex startVertex) {
        if (!adjacencyList.containsKey(startVertex)) {
            System.out.println("Start vertex not found in graph.");
            return;
        }

        System.out.println("\n--- BFS Traversal starting from " + startVertex.getName() + " ---");
        Set<Vertex> visited = new HashSet<>();
        Queue<Vertex> queue = new LinkedList<>();

        visited.add(startVertex);
        queue.add(startVertex);

        while (!queue.isEmpty()) {
            Vertex current = queue.poll();
            System.out.println("  Visited: " + current);

            for (Edge edge : adjacencyList.get(current)) {
                Vertex neighbor = edge.getDestination();
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    
    public void dfs(Vertex startVertex) {
        if (!adjacencyList.containsKey(startVertex)) {
            System.out.println("Start vertex not found in graph.");
            return;
        }

        System.out.println("\n--- DFS Traversal starting from " + startVertex.getName() + " ---");
        Set<Vertex> visited = new HashSet<>();
        dfsRecursive(startVertex, visited);
    }

    private void dfsRecursive(Vertex current, Set<Vertex> visited) {
        visited.add(current);
        System.out.println("  Visited: " + current);

        for (Edge edge : adjacencyList.get(current)) {
            Vertex neighbor = edge.getDestination();
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited);
            }
        }
    }

    
    public List<Edge> primsMST() {
        if (adjacencyList.isEmpty()) {
            return new ArrayList<>();
        }

        List<Edge> mstEdges = new ArrayList<>();
        Set<Vertex> visited = new HashSet<>();

        
        Vertex start = adjacencyList.keySet().iterator().next();
        visited.add(start);

        
        while (visited.size() < adjacencyList.size()) {
            Edge minEdge = null;
            double minWeight = Double.MAX_VALUE;

            
            for (Vertex u : visited) {
                for (Edge edge : adjacencyList.get(u)) {
                    Vertex v = edge.getDestination();
                    if (!visited.contains(v)) {
                        if (edge.getWeight() < minWeight) {
                            minWeight = edge.getWeight();
                            minEdge = edge;
                        }
                    }
                }
            }

            if (minEdge == null) {
               
                break;
            }

            mstEdges.add(minEdge);
            visited.add(minEdge.getDestination());
        }

        return mstEdges;
    }

    
    public void visualize() {
        System.out.println("\n==================================================");
        System.out.println("           GRAPH RELATIONSHIP VISUALIZATION       ");
        System.out.println("==================================================");
        for (Map.Entry<Vertex, List<Edge>> entry : adjacencyList.entrySet()) {
            Vertex u = entry.getKey();
            System.out.print(u.name + " (" + u.type + ") connected to: \n");
            for (Edge edge : entry.getValue()) {
                System.out.printf("  -> [%.1f] %s (%s)\n", edge.weight, edge.destination.name, edge.destination.type);
            }
            System.out.println();
        }
        System.out.println("==================================================\n");
    }

    
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("      GRAPHS MODULE TEST RUNNER - JOBMATCH PRO X  ");
        System.out.println("==================================================");

       
        Candidate c1 = new Candidate(101, "Alice Smith", 5, "Immediate");
        Candidate c2 = new Candidate(102, "Bob Miller", 2, "Immediate");

        Skill s1 = new Skill(1, "Java");
        Skill s2 = new Skill(2, "SQL");
        Skill s3 = new Skill(3, "Python");

        Job j1 = new Job(501, "Sr. Software Engineer", "High", 4);
        Job j2 = new Job(502, "Junior Data Analyst", "Medium", 1);

        
        Vertex vAlice = new Vertex("C101", c1.getName(), VertexType.CANDIDATE, c1);
        Vertex vBob = new Vertex("C102", c2.getName(), VertexType.CANDIDATE, c2);

        Vertex vJava = new Vertex("S1", s1.getName(), VertexType.SKILL, s1);
        Vertex vSql = new Vertex("S2", s2.getName(), VertexType.SKILL, s2);
        Vertex vPython = new Vertex("S3", s3.getName(), VertexType.SKILL, s3);

        Vertex vSrDeveloper = new Vertex("J501", j1.getTitle(), VertexType.JOB, j1);
        Vertex vJrAnalyst = new Vertex("J502", j2.getTitle(), VertexType.JOB, j2);

        
        Graph recruitmentGraph = new Graph();

      
        recruitmentGraph.addEdge(vAlice, vJava, 5.0);
        recruitmentGraph.addEdge(vAlice, vSql, 4.0);
        recruitmentGraph.addEdge(vBob, vPython, 4.0);
        recruitmentGraph.addEdge(vBob, vSql, 3.0);

        
        recruitmentGraph.addEdge(vJava, vSrDeveloper, 9.0);
        recruitmentGraph.addEdge(vSql, vSrDeveloper, 6.0);
        recruitmentGraph.addEdge(vPython, vJrAnalyst, 8.0);
        recruitmentGraph.addEdge(vSql, vJrAnalyst, 7.0);

                recruitmentGraph.visualize();

                recruitmentGraph.bfs(vAlice);
        recruitmentGraph.dfs(vAlice);

                System.out.println("\n--------------------------------------------------");
        System.out.println("        MINIMUM SPANNING TREE (PRIM'S ALGORITHM)  ");
        System.out.println("--------------------------------------------------");
        List<Edge> mst = recruitmentGraph.primsMST();
        double totalWeight = 0;
        for (Edge edge : mst) {
            System.out.println("MST Path: " + edge);
            totalWeight += edge.getWeight();
        }
        System.out.printf("Total MST Connection Weight: %.1f\n", totalWeight);
        System.out.println("--------------------------------------------------\n");

        System.out.println("==================================================");
        System.out.println("             GRAPH TESTS COMPLETED                ");
        System.out.println("==================================================");
    }
}
