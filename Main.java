
import java.util.*;
import java.io.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static CityGraph graph = new CityGraph();
    static HashTable directory = new HashTable();

    static final String FILE = "data/city.txt";

    public static void main(String[] args) {

        loadCity();

        int choice;

        do {
            System.out.println("\n====================================");
            System.out.println("       CITYLINK NETWORK PLANNER");
            System.out.println("====================================");
            System.out.println("1. Location Directory (Hashing)");
            System.out.println("2. City Map (Graph)");
            System.out.println("3. Network Check (BFS & DFS)");
            System.out.println("4. Fibre Network Planner (MST)");
            System.out.println("5. Emergency Dispatch (Dijkstra)");
            System.out.println("6. Fire Station Planner (Floyd-Warshall)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = readInt();

            switch (choice) {
                case 1: locationMenu(); break;
                case 2: graphMenu(); break;
                case 3: networkMenu(); break;
                case 4: mstMenu(); break;
                case 5: emergencyMenu(); break;
                case 6: fireStationMenu(); break;
                case 0: System.out.println("Thank you for using CityLink!"); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    static double readDouble() {
        while (!sc.hasNextDouble()) {
            System.out.print("Enter a valid distance: ");
            sc.next();
        }
        return sc.nextDouble();
    }

    static String readName() {
        return sc.next().trim();
    }

    static void loadCity() {

        try {
            Scanner file = new Scanner(new File(FILE));

            int locations = file.nextInt();
            int roads = file.nextInt();

            for (int i = 0; i < locations; i++) {
                String name = file.next();
                String type = file.next();

                graph.addLocation(name, type);
                directory.insert(name, i);
            }

            for (int i = 0; i < roads; i++) {
                String from = file.next();
                String to = file.next();
                double distance = file.nextDouble();

                int u = directory.search(from);
                int v = directory.search(to);

                if (u != -1 && v != -1)
                    graph.addRoad(u, v, distance);
            }

            file.close();
            System.out.println("City data loaded successfully!");

        } catch (Exception e) {
            System.out.println("city.txt not found. Starting empty city.");
        }
    }

    static void locationMenu() {

        int choice;

        do {
            System.out.println("\n--- LOCATION DIRECTORY ---");
            System.out.println("1. Search Location");
            System.out.println("2. Add Location");
            System.out.println("3. Delete Location");
            System.out.println("4. Display Hash Table");
            System.out.println("0. Back");
            System.out.print("Choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter location name: ");
                    String name = readName();
                    int index = directory.search(name);

                    if (index == -1 || !graph.active[index]) {
                        System.out.println("Location not found!");
                    } else {
                        graph.showLocation(index);
                    }
                    break;

                case 2:
                    System.out.print("Enter new location name: ");
                    String newName = readName();

                    if (directory.search(newName) != -1) {
                        System.out.println("Location already exists!");
                        break;
                    }

                    System.out.print("Enter type (H/N): ");
                    String type = readName().toUpperCase();

                    if (!type.equals("H") && !type.equals("N")) {
                        System.out.println("Invalid type!");
                        break;
                    }

                    int newIndex = graph.addLocation(newName, type);
                    directory.insert(newName, newIndex);

                    System.out.println("Location added successfully!");
                    break;

                case 3:
                    System.out.print("Enter location to delete: ");
                    String deleteName = readName();

                    int deleteIndex = directory.search(deleteName);

                    if (deleteIndex == -1 || !graph.active[deleteIndex]) {
                        System.out.println("Location not found!");
                    } else {
                        graph.deleteLocation(deleteIndex);
                        directory.delete(deleteName);
                        System.out.println("Location deleted successfully!");
                    }
                    break;

                case 4:
                    directory.display(graph);
                    break;
            }

        } while (choice != 0);
    }

    static void graphMenu() {

        int choice;

        do {
            System.out.println("\n--- CITY MAP ---");
            System.out.println("1. Display Adjacency List");
            System.out.println("2. Display Adjacency Matrix");
            System.out.println("3. Add Road");
            System.out.println("4. Remove Road");
            System.out.println("5. City Statistics");
            System.out.println("0. Back");
            System.out.print("Choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    graph.displayList();
                    break;

                case 2:
                    graph.displayMatrix();
                    break;

                case 3:
                    System.out.print("From: ");
                    int u = directory.search(readName());

                    System.out.print("To: ");
                    int v = directory.search(readName());

                    if (!graph.valid(u) || !graph.valid(v) || u == v) {
                        System.out.println("Invalid locations!");
                        break;
                    }

                    System.out.print("Distance in km: ");
                    double d = readDouble();

                    if (d <= 0) {
                        System.out.println("Distance must be positive!");
                        break;
                    }

                    graph.addRoad(u, v, d);
                    System.out.println("Road added!");
                    break;

                case 4:
                    System.out.print("From: ");
                    int a = directory.search(readName());

                    System.out.print("To: ");
                    int b = directory.search(readName());

                    if (!graph.valid(a) || !graph.valid(b) ||
                            graph.matrix[a][b] == 0) {
                        System.out.println("Road not found!");
                    } else {
                        graph.removeRoad(a, b);
                        System.out.println("Road removed!");
                    }
                    break;

                case 5:
                    graph.statistics();
                    break;
            }

        } while (choice != 0);
    }

    static void networkMenu() {

        System.out.println("\n--- NETWORK CHECK ---");

        System.out.print("Enter starting location: ");
        int start = directory.search(readName());

        if (!graph.valid(start)) {
            System.out.println("Invalid location!");
            return;
        }

        graph.bfs(start);
        graph.dfs(start);

        graph.connectedComponents();

        System.out.print("\nEnter source for fewest roads: ");
        int u = directory.search(readName());

        System.out.print("Enter destination: ");
        int v = directory.search(readName());

        if (!graph.valid(u) || !graph.valid(v)) {
            System.out.println("Invalid locations!");
            return;
        }

        graph.fewestRoads(u, v);
    }

    static void mstMenu() {

        System.out.println("\n--- FIBRE NETWORK PLANNER ---");

        graph.kruskal();

        System.out.print("\nEnter central office location for Prim: ");
        int start = directory.search(readName());

        if (!graph.valid(start)) {
            System.out.println("Invalid location!");
            return;
        }

        graph.prim(start);
    }

    static void emergencyMenu() {

        System.out.println("\n--- EMERGENCY DISPATCH ---");

        System.out.print("Enter emergency location: ");
        int emergency = directory.search(readName());

        if (!graph.valid(emergency)) {
            System.out.println("Invalid location!");
            return;
        }

        graph.emergency(emergency);

        System.out.print("\nDo you want to close a road? (1=Yes, 0=No): ");
        int choice = readInt();

        if (choice == 1) {

            System.out.print("Enter first location: ");
            int u = directory.search(readName());

            System.out.print("Enter second location: ");
            int v = directory.search(readName());

            if (!graph.valid(u) || !graph.valid(v) ||
                    graph.matrix[u][v] == 0) {
                System.out.println("Invalid road!");
                return;
            }

            graph.closeRoad(u, v, emergency);
        }
    }

    static void fireStationMenu() {

        System.out.println("\n--- FIRE STATION PLANNER ---");

        graph.floydWarshall();

        System.out.print("\nEnter source location: ");
        int u = directory.search(readName());

        System.out.print("Enter destination location: ");
        int v = directory.search(readName());

        if (!graph.valid(u) || !graph.valid(v)) {
            System.out.println("Invalid locations!");
            return;
        }

        graph.showShortestPath(u, v);
        graph.recommendFireStation();
    }

    // ================= HASH TABLE =================

    static class HashTable {

        static class Entry {
            String key;
            int index;
            Entry next;

            Entry(String key, int index) {
                this.key = key;
                this.index = index;
            }
        }

        Entry[] table = new Entry[31];
        int size = 0;
        int collisions = 0;

        int hash(String key) {
            int hash = 0;

            for (int i = 0; i < key.length(); i++) {
                hash = (hash * 31 + key.charAt(i)) % table.length;
            }

            return Math.abs(hash);
        }

        void insert(String key, int index) {

            int bucket = hash(key);

            Entry current = table[bucket];

            while (current != null) {
                if (current.key.equalsIgnoreCase(key)) {
                    current.index = index;
                    return;
                }
                current = current.next;
            }

            if (table[bucket] != null)
                collisions++;

            Entry newEntry = new Entry(key, index);
            newEntry.next = table[bucket];
            table[bucket] = newEntry;

            size++;
        }

        int search(String key) {

            int bucket = hash(key);
            Entry current = table[bucket];

            while (current != null) {
                if (current.key.equalsIgnoreCase(key))
                    return current.index;

                current = current.next;
            }

            return -1;
        }

        void delete(String key) {

            int bucket = hash(key);

            Entry current = table[bucket];
            Entry previous = null;

            while (current != null) {

                if (current.key.equalsIgnoreCase(key)) {

                    if (previous == null)
                        table[bucket] = current.next;
                    else
                        previous.next = current.next;

                    size--;
                    return;
                }

                previous = current;
                current = current.next;
            }
        }

        void display(CityGraph graph) {

            System.out.println("\nHASH TABLE");

            for (int i = 0; i < table.length; i++) {

                System.out.print(i + " : ");

                Entry current = table[i];

                while (current != null) {
                    if (graph.valid(current.index))
                        System.out.print(current.key + " -> ");

                    current = current.next;
                }

                System.out.println("NULL");
            }

            System.out.println("Entries: " + size);
            System.out.println("Collisions: " + collisions);
            System.out.println("Load Factor: " +
                    (double) size / table.length);
        }
    }

    // ================= GRAPH =================

    static class CityGraph {

        static final int MAX = 100;

        String[] names = new String[MAX];
        String[] types = new String[MAX];

        boolean[] active = new boolean[MAX];

        double[][] matrix = new double[MAX][MAX];

        int n = 0;

        int addLocation(String name, String type) {

            if (n >= MAX)
                return -1;

            names[n] = name;
            types[n] = type;
            active[n] = true;

            return n++;
        }

        boolean valid(int index) {
            return index >= 0 && index < n && active[index];
        }

        void addRoad(int u, int v, double distance) {

            if (!valid(u) || !valid(v))
                return;

            matrix[u][v] = distance;
            matrix[v][u] = distance;
        }

        void removeRoad(int u, int v) {
            matrix[u][v] = 0;
            matrix[v][u] = 0;
        }

        void deleteLocation(int index) {

            if (!valid(index))
                return;

            active[index] = false;

            for (int i = 0; i < n; i++) {
                matrix[index][i] = 0;
                matrix[i][index] = 0;
            }
        }

        int countLocations() {

            int count = 0;

            for (int i = 0; i < n; i++)
                if (active[i])
                    count++;

            return count;
        }

        int countRoads() {

            int count = 0;

            for (int i = 0; i < n; i++) {
                if (!active[i])
                    continue;

                for (int j = i + 1; j < n; j++) {
                    if (active[j] && matrix[i][j] > 0)
                        count++;
                }
            }

            return count;
        }

        void showLocation(int index) {

            System.out.println("\nLocation: " + names[index]);
            System.out.println("Type: " +
                    (types[index].equals("H") ? "Hospital" : "Normal"));

            System.out.println("Connected Roads:");

            for (int j = 0; j < n; j++) {
                if (valid(j) && matrix[index][j] > 0)
                    System.out.println(names[j] + " - " +
                            matrix[index][j] + " km");
            }
        }

        void displayList() {

            System.out.println("\nADJACENCY LIST");

            for (int i = 0; i < n; i++) {

                if (!active[i])
                    continue;

                System.out.print(names[i] + " -> ");

                for (int j = 0; j < n; j++) {

                    if (valid(j) && matrix[i][j] > 0)
                        System.out.print(names[j] + "(" +
                                matrix[i][j] + " km), ");
                }

                System.out.println();
            }
        }

        void displayMatrix() {

            System.out.println("\nADJACENCY MATRIX");

            System.out.printf("%15s", "");

            for (int i = 0; i < n; i++)
                if (active[i])
                    System.out.printf("%12s", names[i]);

            System.out.println();

            for (int i = 0; i < n; i++) {

                if (!active[i])
                    continue;

                System.out.printf("%15s", names[i]);

                for (int j = 0; j < n; j++) {

                    if (active[j]) {
                        if (matrix[i][j] == 0)
                            System.out.printf("%12s", "-");
                        else
                            System.out.printf("%12.1f", matrix[i][j]);
                    }
                }

                System.out.println();
            }
        }

        void statistics() {

            System.out.println("Total Locations: " + countLocations());
            System.out.println("Total Roads: " + countRoads());

            int max = -1;
            int busiest = -1;

            for (int i = 0; i < n; i++) {

                if (!active[i])
                    continue;

                int degree = 0;

                for (int j = 0; j < n; j++)
                    if (active[j] && matrix[i][j] > 0)
                        degree++;

                if (degree > max) {
                    max = degree;
                    busiest = i;
                }
            }

            if (busiest != -1)
                System.out.println("Busiest Junction: " +
                        names[busiest] + " (" + max + " roads)");
        }

        // ================= BFS =================

        void bfs(int start) {

            boolean[] visited = new boolean[n];
            Queue<Integer> queue = new LinkedList<>();

            queue.add(start);
            visited[start] = true;

            System.out.print("\nBFS Order: ");

            while (!queue.isEmpty()) {

                int u = queue.poll();

                System.out.print(names[u] + " ");

                for (int v = 0; v < n; v++) {

                    if (valid(v) && matrix[u][v] > 0 &&
                            !visited[v]) {

                        visited[v] = true;
                        queue.add(v);
                    }
                }
            }

            System.out.println();
        }

        // ================= DFS =================

        void dfs(int start) {

            boolean[] visited = new boolean[n];

            System.out.print("DFS Order: ");

            dfsVisit(start, visited);

            System.out.println();
        }

        void dfsVisit(int u, boolean[] visited) {

            visited[u] = true;

            System.out.print(names[u] + " ");

            for (int v = 0; v < n; v++) {

                if (valid(v) && matrix[u][v] > 0 &&
                        !visited[v]) {

                    dfsVisit(v, visited);
                }
            }
        }

        // ================= CONNECTIVITY =================

        void connectedComponents() {

            boolean[] visited = new boolean[n];
            int components = 0;

            for (int i = 0; i < n; i++) {

                if (active[i] && !visited[i]) {

                    components++;

                    System.out.print("\nArea " + components + ": ");

                    componentDFS(i, visited);
                }
            }

            if (components == 1)
                System.out.println("\n\nWhole city is connected.");
            else
                System.out.println("\n\nCity is NOT connected. Areas: "
                        + components);
        }

        void componentDFS(int u, boolean[] visited) {

            visited[u] = true;

            System.out.print(names[u] + " ");

            for (int v = 0; v < n; v++) {

                if (valid(v) && matrix[u][v] > 0 &&
                        !visited[v]) {

                    componentDFS(v, visited);
                }
            }
        }

        void fewestRoads(int start, int end) {

            int[] parent = new int[n];
            Arrays.fill(parent, -1);

            boolean[] visited = new boolean[n];

            Queue<Integer> queue = new LinkedList<>();

            queue.add(start);
            visited[start] = true;

            while (!queue.isEmpty()) {

                int u = queue.poll();

                if (u == end)
                    break;

                for (int v = 0; v < n; v++) {

                    if (valid(v) && matrix[u][v] > 0 &&
                            !visited[v]) {

                        visited[v] = true;
                        parent[v] = u;
                        queue.add(v);
                    }
                }
            }

            if (!visited[end]) {
                System.out.println("No route available!");
                return;
            }

            ArrayList<Integer> path = new ArrayList<>();

            for (int v = end; v != -1; v = parent[v])
                path.add(v);

            Collections.reverse(path);

            System.out.print("Fewest Roads Route: ");

            for (int i : path)
                System.out.print(names[i] + " ");

            System.out.println("\nNumber of Roads: " +
                    (path.size() - 1));
        }

        // ================= KRUSKAL =================

        void kruskal() {

            System.out.println("\nKRUSKAL ALGORITHM");

            ArrayList<Edge> edges = getEdges();

            for (int i = 0; i < edges.size(); i++) {
                for (int j = i + 1; j < edges.size(); j++) {

                    if (edges.get(i).weight > edges.get(j).weight) {
                        Edge temp = edges.get(i);
                        edges.set(i, edges.get(j));
                        edges.set(j, temp);
                    }
                }
            }

            DisjointSet ds = new DisjointSet(n);

            double total = 0;
            int accepted = 0;

            for (Edge e : edges) {

                if (ds.find(e.u) != ds.find(e.v)) {

                    ds.union(e.u, e.v);

                    System.out.println("ACCEPTED: " +
                            names[e.u] + " - " + names[e.v] +
                            " = " + e.weight + " km (No cycle)");

                    total += e.weight;
                    accepted++;

                } else {

                    System.out.println("REJECTED: " +
                            names[e.u] + " - " + names[e.v] +
                            " (Would create a cycle)");
                }
            }

            System.out.println("Total Cable Length: " + total + " km");

            if (accepted != countLocations() - 1)
                System.out.println("MST does not exist: city is disconnected.");
        }

        ArrayList<Edge> getEdges() {

            ArrayList<Edge> edges = new ArrayList<>();

            for (int i = 0; i < n; i++) {

                if (!active[i])
                    continue;

                for (int j = i + 1; j < n; j++) {

                    if (active[j] && matrix[i][j] > 0)
                        edges.add(new Edge(i, j, matrix[i][j]));
                }
            }

            return edges;
        }

        // ================= PRIM =================

        void prim(int start) {

            System.out.println("\nPRIM ALGORITHM");

            boolean[] visited = new boolean[n];

            MinHeap heap = new MinHeap();

            visited[start] = true;

            addAdjacentEdges(start, visited, heap);

            double total = 0;
            int accepted = 0;

            while (!heap.isEmpty()) {

                Edge e = heap.remove();

                if (visited[e.v])
                    continue;

                visited[e.v] = true;

                System.out.println(names[e.u] + " - " +
                        names[e.v] + " = " + e.weight + " km");

                total += e.weight;
                accepted++;

                addAdjacentEdges(e.v, visited, heap);
            }

            System.out.println("Total Cable Length: " + total + " km");

            if (accepted != countLocations() - 1)
                System.out.println("MST does not exist: city is disconnected.");
        }

        void addAdjacentEdges(int u, boolean[] visited, MinHeap heap) {

            for (int v = 0; v < n; v++) {

                if (valid(v) && !visited[v] && matrix[u][v] > 0)
                    heap.add(new Edge(u, v, matrix[u][v]));
            }
        }

        // ================= DIJKSTRA =================

        void emergency(int emergency) {

            int hospital = -1;
            double best = Double.MAX_VALUE;

            double[] dist = new double[n];
            int[] parent = new int[n];

            dijkstra(emergency, dist, parent);

            for (int i = 0; i < n; i++) {

                if (valid(i) && types[i].equals("H") &&
                        dist[i] < best) {

                    best = dist[i];
                    hospital = i;
                }
            }

            if (hospital == -1 || best == Double.MAX_VALUE) {
                System.out.println("No reachable hospital found!");
                return;
            }

            System.out.println("Nearest Hospital: " + names[hospital]);

            printPath(hospital, emergency, parent);

            System.out.println("Distance: " + best + " km");
        }

        void dijkstra(int start, double[] dist, int[] parent) {

            boolean[] visited = new boolean[n];

            Arrays.fill(dist, Double.MAX_VALUE);
            Arrays.fill(parent, -1);

            dist[start] = 0;

            for (int count = 0; count < countLocations(); count++) {

                int u = -1;
                double min = Double.MAX_VALUE;

                for (int i = 0; i < n; i++) {

                    if (active[i] && !visited[i] && dist[i] < min) {
                        min = dist[i];
                        u = i;
                    }
                }

                if (u == -1)
                    break;

                visited[u] = true;

                for (int v = 0; v < n; v++) {

                    if (valid(v) && matrix[u][v] > 0 &&
                            !visited[v] &&
                            dist[u] + matrix[u][v] < dist[v]) {

                        dist[v] = dist[u] + matrix[u][v];
                        parent[v] = u;
                    }
                }
            }
        }

        void printPath(int start, int end, int[] parent) {

            ArrayList<Integer> path = new ArrayList<>();

            for (int v = end; v != -1; v = parent[v])
                path.add(v);

            Collections.reverse(path);

            System.out.print("Route: ");

            for (int i = 0; i < path.size(); i++) {

                System.out.print(names[path.get(i)]);

                if (i < path.size() - 1)
                    System.out.print(" -> ");
            }

            System.out.println();
        }

        void closeRoad(int u, int v, int emergency) {

            double oldDistance = matrix[u][v];

            double[] oldDist = new double[n];
            int[] oldParent = new int[n];

            dijkstra(emergency, oldDist, oldParent);

            int hospital = -1;
            double best = Double.MAX_VALUE;

            for (int i = 0; i < n; i++) {

                if (valid(i) && types[i].equals("H") &&
                        oldDist[i] < best) {

                    best = oldDist[i];
                    hospital = i;
                }
            }

            if (hospital == -1 || best == Double.MAX_VALUE) {
                System.out.println("No reachable hospital found!");
                return;
            }

            double oldRoute = oldDist[hospital];

            removeRoad(u, v);

            double[] newDist = new double[n];
            int[] newParent = new int[n];

            dijkstra(emergency, newDist, newParent);

            System.out.println("\nROAD CLOSED!");

            if (newDist[hospital] == Double.MAX_VALUE) {
                System.out.println("Hospital is no longer reachable!");
            } else {

                System.out.println("New Route: ");
                printPath(hospital, emergency, newParent);

                System.out.println("New Distance: " +
                        newDist[hospital] + " km");

                System.out.println("Old Distance: " +
                        oldRoute + " km");

                System.out.println("Extra Distance: " +
                        (newDist[hospital] - oldRoute) + " km");
            }
        }

        // ================= FLOYD WARSHALL =================

        double[][] floydDist;
        int[][] next;

        void floydWarshall() {

            floydDist = new double[n][n];
            next = new int[n][n];

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (!active[i] || !active[j]) {
                        floydDist[i][j] = Double.POSITIVE_INFINITY;
                        next[i][j] = -1;
                    } else if (i == j) {
                        floydDist[i][j] = 0;
                        next[i][j] = j;
                    } else if (matrix[i][j] > 0) {
                        floydDist[i][j] = matrix[i][j];
                        next[i][j] = j;
                    } else {
                        floydDist[i][j] = Double.POSITIVE_INFINITY;
                        next[i][j] = -1;
                    }
                }
            }

            for (int k = 0; k < n; k++) {

                for (int i = 0; i < n; i++) {

                    for (int j = 0; j < n; j++) {

                        if (floydDist[i][k] != Double.POSITIVE_INFINITY &&
                                floydDist[k][j] != Double.POSITIVE_INFINITY &&
                                floydDist[i][k] + floydDist[k][j] <
                                        floydDist[i][j]) {

                            floydDist[i][j] =
                                    floydDist[i][k] + floydDist[k][j];

                            next[i][j] = next[i][k];
                        }
                    }
                }
            }

            System.out.println("\nALL PAIRS SHORTEST DISTANCE TABLE");

            System.out.printf("%15s", "");

            for (int i = 0; i < n; i++)
                if (active[i])
                    System.out.printf("%12s", names[i]);

            System.out.println();

            for (int i = 0; i < n; i++) {

                if (!active[i])
                    continue;

                System.out.printf("%15s", names[i]);

                for (int j = 0; j < n; j++) {

                    if (!active[j])
                        continue;

                    if (floydDist[i][j] ==
                            Double.POSITIVE_INFINITY) {

                        System.out.printf("%12s", "INF");

                    } else {

                        System.out.printf("%12.1f", floydDist[i][j]);
                    }
                }

                System.out.println();
            }
        }

        void showShortestPath(int u, int v) {

            if (floydDist == null) {
                System.out.println("Run Floyd-Warshall first!");
                return;
            }

            if (next[u][v] == -1) {
                System.out.println("No path exists!");
                return;
            }

            System.out.print("Shortest Path: ");

            int current = u;

            System.out.print(names[current]);

            while (current != v) {

                current = next[current][v];

                System.out.print(" -> " + names[current]);
            }

            System.out.println("\nDistance: " +
                    floydDist[u][v] + " km");
        }

        void recommendFireStation() {

            double best = Double.MAX_VALUE;
            int location = -1;

            for (int i = 0; i < n; i++) {

                if (!active[i])
                    continue;

                double farthest = 0;
                boolean reachable = true;

                for (int j = 0; j < n; j++) {

                    if (!active[j])
                        continue;

                    if (floydDist[i][j] ==
                            Double.POSITIVE_INFINITY) {
                        reachable = false;
                        break;
                    }

                    farthest = Math.max(farthest, floydDist[i][j]);
                }

                if (reachable && farthest < best) {
                    best = farthest;
                    location = i;
                }
            }

            if (location == -1) {
                System.out.println("No single location can reach the whole city.");
            } else {
                System.out.println("\nRECOMMENDED FIRE STATION LOCATION");
                System.out.println("Location: " + names[location]);
                System.out.println("Farthest Distance: " + best + " km");
            }
        }
    }

    // ================= EDGE =================

    static class Edge {

        int u, v;
        double weight;

        Edge(int u, int v, double weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }
    }

    // ================= DISJOINT SET =================

    static class DisjointSet {

        int[] parent;
        int[] rank;

        DisjointSet(int n) {

            parent = new int[n];
            rank = new int[n];

            for (int i = 0; i < n; i++)
                parent[i] = i;
        }

        int find(int x) {

            if (parent[x] != x)
                parent[x] = find(parent[x]);

            return parent[x];
        }

        void union(int x, int y) {

            int rootX = find(x);
            int rootY = find(y);

            if (rootX == rootY)
                return;

            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
        }
    }

    // ================= CUSTOM MIN HEAP =================

    static class MinHeap {

        ArrayList<Edge> heap = new ArrayList<>();

        boolean isEmpty() {
            return heap.isEmpty();
        }

        void add(Edge e) {

            heap.add(e);

            int i = heap.size() - 1;

            while (i > 0) {

                int parent = (i - 1) / 2;

                if (heap.get(parent).weight <= heap.get(i).weight)
                    break;

                swap(parent, i);
                i = parent;
            }
        }

        Edge remove() {

            Edge result = heap.get(0);

            Edge last = heap.remove(heap.size() - 1);

            if (!heap.isEmpty()) {

                heap.set(0, last);

                int i = 0;

                while (true) {

                    int left = 2 * i + 1;
                    int right = 2 * i + 2;
                    int smallest = i;

                    if (left < heap.size() &&
                            heap.get(left).weight <
                                    heap.get(smallest).weight)
                        smallest = left;

                    if (right < heap.size() &&
                            heap.get(right).weight <
                                    heap.get(smallest).weight)
                        smallest = right;

                    if (smallest == i)
                        break;

                    swap(i, smallest);
                    i = smallest;
                }
            }

            return result;
        }

        void swap(int i, int j) {

            Edge temp = heap.get(i);

            heap.set(i, heap.get(j));
            heap.set(j, temp);
        }
    }
}
