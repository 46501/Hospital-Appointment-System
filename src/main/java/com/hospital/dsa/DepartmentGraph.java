package com.hospital.dsa;

import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class DepartmentGraph {

    // Adjacency list representation
    private final Map<String, List<String>> adjList = new HashMap<>();

    public DepartmentGraph() {
        // Initialize default hospital departments
        addEdge("Reception", "Cardiology");
        addEdge("Reception", "Neurology");
        addEdge("Reception", "Orthopedics");
        addEdge("Reception", "General Physician");
        addEdge("Cardiology", "Pharmacy");
        addEdge("Neurology", "Pharmacy");
        addEdge("Orthopedics", "Physiotherapy");
        addEdge("Physiotherapy", "Pharmacy");
        addEdge("General Physician", "Pharmacy");
        addEdge("Reception", "Emergency");
        addEdge("Emergency", "ICU");
        addEdge("Emergency", "Operation Theater");
    }

    public void addEdge(String src, String dest) {
        adjList.computeIfAbsent(src, k -> new ArrayList<>()).add(dest);
        adjList.computeIfAbsent(dest, k -> new ArrayList<>()).add(src); // Undirected graph
    }

    public List<String> getShortestPathBFS(String startNode, String endNode) {
        if (!adjList.containsKey(startNode) || !adjList.containsKey(endNode)) {
            return Collections.emptyList();
        }

        Queue<String> queue = new LinkedList<>();
        Map<String, String> parentMap = new HashMap<>();
        Set<String> visited = new HashSet<>();

        queue.add(startNode);
        visited.add(startNode);
        parentMap.put(startNode, null);

        boolean found = false;

        while (!queue.isEmpty()) {
            String curr = queue.poll();

            if (curr.equals(endNode)) {
                found = true;
                break;
            }

            for (String neighbor : adjList.getOrDefault(curr, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parentMap.put(neighbor, curr);
                    queue.add(neighbor);
                }
            }
        }

        if (!found) return Collections.emptyList();

        // Reconstruct path
        List<String> path = new ArrayList<>();
        String curr = endNode;
        while (curr != null) {
            path.add(curr);
            curr = parentMap.get(curr);
        }
        Collections.reverse(path);
        return path;
    }
    
    public Set<String> getAllDepartments() {
        return adjList.keySet();
    }
}
