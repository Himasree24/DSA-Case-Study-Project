class BellmanFordBMTC {

    static class Edge {
        int src, dest, weight;

        Edge(int s, int d, int w) {
            src = s;
            dest = d;
            weight = w;
        }
    }

    public static void main(String[] args) {

        String[] hubs = {
            "MJC", "KEM", "JAY",
            "KOR", "WHF", "HBR", "MRT"
        };

        int V = 7;

        Edge[] edges = {
            new Edge(0,1,8),    // MJC -> KEM
            new Edge(0,2,5),    // MJC -> JAY
            new Edge(1,3,12),   // KEM -> KOR
            new Edge(2,3,7),    // JAY -> KOR
            new Edge(2,5,10),   // JAY -> HBR
            new Edge(3,4,4),    // KOR -> WHF
            new Edge(3,6,9),    // KOR -> MRT
            new Edge(4,6,-3),   // WHF -> MRT
            new Edge(5,4,6),    // HBR -> WHF
            new Edge(1,5,3),    // KEM -> HBR
            new Edge(5,6,11)    // HBR -> MRT
        };

        int[] dist = new int[V];

        for(int i=0;i<V;i++)
            dist[i] = Integer.MAX_VALUE;

        dist[0] = 0; // Source MJC

        System.out.println("Initial Distances:");
        printDistances(hubs, dist);

        for(int i=1;i<V;i++) {

            System.out.println("\nIteration " + i);

            for(Edge e : edges) {

                if(dist[e.src] != Integer.MAX_VALUE &&
                   dist[e.src] + e.weight < dist[e.dest]) {

                    dist[e.dest] =
                        dist[e.src] + e.weight;

                    System.out.println(
                        hubs[e.src] + " -> " +
                        hubs[e.dest] +
                        " updated to " +
                        dist[e.dest]
                    );
                }
            }

            printDistances(hubs, dist);
        }

        boolean negativeCycle = false;

        for(Edge e : edges) {
            if(dist[e.src] != Integer.MAX_VALUE &&
               dist[e.src] + e.weight < dist[e.dest]) {
                negativeCycle = true;
                break;
            }
        }

        if(negativeCycle)
            System.out.println("\nNegative Cycle Detected!");
        else
            System.out.println("\nNo Negative Cycle Found.");

        System.out.println("\nFinal Shortest Travel Times from MJC:");
        printDistances(hubs, dist);
    }

    static void printDistances(String[] hubs, int[] dist) {
        for(int i=0;i<hubs.length;i++) {
            System.out.println(
                hubs[i] + " : " +
                (dist[i] == Integer.MAX_VALUE ?
                 "INF" : dist[i] + " min")
            );
        }
    }
}