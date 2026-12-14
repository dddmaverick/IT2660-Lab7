import java.util.List;

class Main {
  public static void main(String[] args) {

    // 1. Define the vertices (buildings) based on the campus map



    String[] vertices = {
      "Liberal Arts",
      "Student Services",
      "Health Careers & Sciences",
      "Health Technologies Center",
      "Recreation Center",
      "Technology Learning Center",
      "Business & Technology",
      "Theatre"
    };

    // 2-Define Edges



    int[][] edges = {
      {0, 1}, {1, 0},
      {0, 7}, {7, 0},
      {1, 4}, {4, 1},
      {1, 5}, {5, 1},
      {1, 6}, {6, 1},
      {1, 7}, {7, 1},
      {2, 3}, {3, 2},
      {2, 4}, {4, 2},
      {3, 4}, {4, 3},
      {6, 7}, {7, 6}
    };

    // 3. Create the graph using the vertices and edges

    UnweightedGraph<String> graph =
        new UnweightedGraph<>(vertices, edges);

    // 4. Perform a depth-first search (DFS)

    UnweightedGraph<String>.SearchTree dfs = graph.dfs(6);

    // 5. Retrieve and print the search order of the DFS traversal


    List<Integer> searchOrder = dfs.getSearchOrder();

    System.out.println("Search order:");

    for (int i : searchOrder) {
      System.out.println(graph.getVertex(i));
    }

    // 6. Print the parent-child relationships


    System.out.println("\nParent-child relationships:");

    for (int i : searchOrder) {
      if (dfs.getParent(i) != -1) {
        System.out.println(graph.getVertex(dfs.getParent(i))
            + " -> " + graph.getVertex(i));
      }
    }

    // 7. Call the printPath method


    System.out.println("\nPaths:");

    dfs.printPath(3);
    System.out.println();

    dfs.printPath(1);
    System.out.println();

    dfs.printPath(4);
    System.out.println();

    // 8. Call printTree() to print the entire DFS tree
    
    dfs.printTree();
  }
}