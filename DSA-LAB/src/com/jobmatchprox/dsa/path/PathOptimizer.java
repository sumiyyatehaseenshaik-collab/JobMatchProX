package com.jobmatchprox.dsa.path;

import java.util.*;


public class PathOptimizer {

    public static class Edge {
        int source;
        int destination;
        double weight;

        public Edge(int source, int destination, double weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    
    private static class Node implements Comparable<Node> {
        int vertex;
        double distance;

        public Node(int vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node other) {
            return Double.compare(this.distance, other.distance);
        }
    }

    public static List<Integer> topologicalSort(int vertices, List<List<Integer>> adjList) {
        int[] inDegree = new int[vertices];
        for (int u = 0; u < vertices; u++) {
            for (int v : adjList.get(u)) {
                inDegree[v]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < vertices; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);

            for (int v : adjList.get(u)) {
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    queue.add(v);
                }
            }
        }

        if (order.size() != vertices) {
            throw new IllegalStateException("Cycle detected in graph! Topological sort is impossible.");
        }

        return order;
    }

  
    public static void dijkstra(int vertices, List<List<Edge>> adjList, int source, String[] skillNames) {
        double[] dist = new double[vertices];
        int[] parent = new int[vertices];
        Arrays.fill(dist, Double.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[source] = 0.0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(source, 0.0));

        boolean[] visited = new boolean[vertices];

        while (!pq.isEmpty()) {
            Node node = pq.poll();
            int u = node.vertex;

            if (visited[u]) continue;
            visited[u] = true;

            for (Edge edge : adjList.get(u)) {
                int v = edge.destination;
                double weight = edge.weight;

                if (!visited[v] && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    parent[v] = u;
                    pq.add(new Node(v, dist[v]));
                }
            }
        }

        printShortestPaths("Dijkstra", source, dist, parent, skillNames);
    }

    
    public static boolean bellmanFord(int vertices, List<Edge> edges, int source, String[] skillNames) {
        double[] dist = new double[vertices];
        int[] parent = new int[vertices];
        Arrays.fill(dist, Double.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[source] = 0.0;

       
        for (int i = 1; i < vertices; i++) {
            for (Edge edge : edges) {
                int u = edge.source;
                int v = edge.destination;
                double w = edge.weight;

                if (dist[u] != Double.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    parent[v] = u;
                }
            }
        }

        
        for (Edge edge : edges) {
            int u = edge.source;
            int v = edge.destination;
            double w = edge.weight;

            if (dist[u] != Double.MAX_VALUE && dist[u] + w < dist[v]) {
                System.out.println("\n[ERROR] Graph contains a Negative Weight Cycle! Infinite synergy loops detected.");
                return false;
            }
        }

        printShortestPaths("Bellman-Ford", source, dist, parent, skillNames);
        return true;
    }

    
    public static void floydWarshall(int vertices, double[][] matrix, String[] skillNames) {
        double[][] dist = new double[vertices][vertices];

        for (int i = 0; i < vertices; i++) {
            dist[i] = Arrays.copyOf(matrix[i], vertices);
        }

        for (int k = 0; k < vertices; k++) {
            for (int i = 0; i < vertices; i++) {
                for (int j = 0; j < vertices; j++) {
                    if (dist[i][k] != Double.MAX_VALUE && dist[k][j] != Double.MAX_VALUE) {
                        dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                    }
                }
            }
        }

        System.out.println("\n--- Floyd-Warshall All-Pairs Shortest Path Matrix ---");
        System.out.printf("%-20s", "From \\ To");
        for (String skill : skillNames) {
            System.out.printf("%-15s", skill.split(" ")[0]);
        }
        System.out.println();

        for (int i = 0; i < vertices; i++) {
            System.out.printf("%-20s", skillNames[i]);
            for (int j = 0; j < vertices; j++) {
                if (dist[i][j] == Double.MAX_VALUE) {
                    System.out.printf("%-15s", "INF");
                } else {
                    System.out.printf("%-15.1f", dist[i][j]);
                }
            }
            System.out.println();
        }
    }

    private static void printShortestPaths(String algorithm, int source, double[] dist, int[] parent, String[] skillNames) {
        System.out.println("\n--- " + algorithm + " Shortest Paths from: " + skillNames[source] + " ---");
        for (int i = 0; i < dist.length; i++) {
            System.out.printf("Target: %-25s | Min Cost: %-6s | Path: ", 
                skillNames[i], 
                (dist[i] == Double.MAX_VALUE ? "INF" : String.format("%.1f", dist[i]))
            );
            if (dist[i] == Double.MAX_VALUE) {
                System.out.println("Unreachable");
            } else {
                printPath(i, parent, skillNames);
                System.out.println();
            }
        }
    }

    private static void printPath(int current, int[] parent, String[] skillNames) {
        if (current == -1) return;
        printPath(parent[current], parent, skillNames);
        if (parent[current] != -1) {
            System.out.print(" -> ");
        }
        System.out.print(skillNames[current]);
    }

  
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("     PATH OPTIMIZATION MODULE - TEST RUNNER       ");
        System.out.println("==================================================");

        // Core Skills scenario mappings:
        String[] skillNames = {
            "0: Basic Programming",
            "1: Data Structures",
            "2: Database Systems",
            "3: Web Development",
            "4: Spring Framework",
            "5: Cloud Architecture"
        };
        int numSkills = skillNames.length;

        
        System.out.println("\n--------------------------------------------------");
        System.out.println("             1. TOPOLOGICAL SORT RUN              ");
        System.out.println("--------------------------------------------------");
        List<List<Integer>> topoGraph = new ArrayList<>();
        for (int i = 0; i < numSkills; i++) topoGraph.add(new ArrayList<>());

      
        topoGraph.get(0).add(1); 
        topoGraph.get(0).add(3); 
        topoGraph.get(1).add(2); 
        topoGraph.get(3).add(4); 
        topoGraph.get(2).add(5); 
        topoGraph.get(4).add(5); 
        List<Integer> validOrder = topologicalSort(numSkills, topoGraph);
        System.out.println("Recommended Skill Acquisition Learning Sequence:");
        for (int idx : validOrder) {
            System.out.println("  -> " + skillNames[idx]);
        }

       
        System.out.println("\n--------------------------------------------------");
        System.out.println("                 2. DIJKSTRA RUN                  ");
        System.out.println("--------------------------------------------------");
        List<List<Edge>> dijkstraGraph = new ArrayList<>();
        for (int i = 0; i < numSkills; i++) dijkstraGraph.add(new ArrayList<>());

        // Learning transition effort costs in weeks:
        dijkstraGraph.get(0).add(new Edge(0, 1, 4.0)); 
        dijkstraGraph.get(0).add(new Edge(0, 3, 2.0)); 
        dijkstraGraph.get(1).add(new Edge(1, 2, 5.0)); 
        dijkstraGraph.get(3).add(new Edge(3, 4, 3.0));
        dijkstraGraph.get(2).add(new Edge(2, 5, 6.0)); 
        dijkstraGraph.get(4).add(new Edge(4, 5, 2.0));
        dijkstraGraph.get(1).add(new Edge(1, 4, 1.0)); 

        dijkstra(numSkills, dijkstraGraph, 0, skillNames);

       
        System.out.println("\n--------------------------------------------------");
        System.out.println("               3. BELLMAN-FORD RUN                ");
        System.out.println("--------------------------------------------------");
        List<Edge> bfEdges = new ArrayList<>();
       
        bfEdges.add(new Edge(0, 1, 4.0));
        bfEdges.add(new Edge(0, 3, 2.0));
        bfEdges.add(new Edge(1, 2, 5.0));
        bfEdges.add(new Edge(3, 4, 3.0));
        bfEdges.add(new Edge(2, 5, 6.0));
        bfEdges.add(new Edge(4, 5, 2.0));
        bfEdges.add(new Edge(1, 4, 1.0));

     
        bfEdges.add(new Edge(3, 1, -3.0));

        boolean bfSuccess = bellmanFord(numSkills, bfEdges, 0, skillNames);
        if (bfSuccess) {
            System.out.println("[INFO] Bellman-Ford executed successfully without negative cycles.");
        }

       
        System.out.println("\nTesting negative weight loop cycle detection:");
        List<Edge> cyclicalEdges = new ArrayList<>();
        cyclicalEdges.add(new Edge(0, 1, 2.0));
        cyclicalEdges.add(new Edge(1, 2, -1.0));
        cyclicalEdges.add(new Edge(2, 0, -2.0)); 
        bellmanFord(3, cyclicalEdges, 0, new String[]{"S0", "S1", "S2"});

        
        System.out.println("\n--------------------------------------------------");
        System.out.println("               4. FLOYD-WARSHALL RUN              ");
        System.out.println("--------------------------------------------------");
        double[][] fwMatrix = new double[numSkills][numSkills];
        for (int i = 0; i < numSkills; i++) {
            Arrays.fill(fwMatrix[i], Double.MAX_VALUE);
            fwMatrix[i][i] = 0.0;
        }

        // Apply edge weights
        fwMatrix[0][1] = 4.0;
        fwMatrix[0][3] = 2.0;
        fwMatrix[1][2] = 5.0;
        fwMatrix[3][4] = 3.0;
        fwMatrix[2][5] = 6.0;
        fwMatrix[4][5] = 2.0;
        fwMatrix[1][4] = 1.0;

        floydWarshall(numSkills, fwMatrix, skillNames);

        System.out.println("\n==================================================");
        System.out.println("             PATH TESTS COMPLETED                 ");
        System.out.println("==================================================");
    }
}
