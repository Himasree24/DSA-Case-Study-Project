import java.util.*;

class Edge implements Comparable<Edge> {

    char src, dest;
    int weight;

    Edge(char s, char d, int w) {

        src = s;
        dest = d;
        weight = w;
    }

    public int compareTo(Edge e) {

        return this.weight - e.weight;
    }
}

public class KruskalMetroMST {

    static Map<Character, Character> parent =
        new HashMap<>();

    // FIND OPERATION
    static char find(char node) {

        if (parent.get(node) == node)
            return node;

        return find(parent.get(node));
    }

    // UNION OPERATION
    static void union(char a, char b) {

        char rootA = find(a);
        char rootB = find(b);

        parent.put(rootA, rootB);
    }

    public static void main(String[] args) {

        Edge edges[] = {

            new Edge('M', 'H', 4),
            new Edge('K', 'W', 5),
            new Edge('M', 'K', 6),
            new Edge('S', 'E', 7),
            new Edge('M', 'Y', 8),
            new Edge('W', 'S', 8),
            new Edge('K', 'S', 9),
            new Edge('Y', 'H', 9),
            new Edge('M', 'W', 10),
            new Edge('E', 'Y', 11),
            new Edge('M', 'S', 12),
            new Edge('E', 'H', 14)
        };

        char vertices[] = {
            'M', 'K', 'W', 'S',
            'E', 'Y', 'H'
        };

        // INITIALIZE PARENTS
        for (char v : vertices)
            parent.put(v, v);

        Arrays.sort(edges);

        int totalCost = 0;

        System.out.println(
            "\nKRUSKAL MST - BANGALORE METRO\n");

        System.out.println(
            "Accepted Edges:\n");

        for (Edge e : edges) {

            char root1 = find(e.src);
            char root2 = find(e.dest);

            if (root1 != root2) {

                union(root1, root2);

                totalCost += e.weight;

                System.out.println(
                    e.src + " - " +
                    e.dest + " = " +
                    e.weight + " crore");
            }
        }

        System.out.println(
            "\nTotal MST Cost = ₹ "
            + totalCost + " crore");

        // FINAL TREE
        System.out.println(
            "\nFINAL MST DIAGRAM\n");

        System.out.println(
            "              W");

        System.out.println(
            "             / \\");

        System.out.println(
            "           5/   \\8");

        System.out.println(
            "           /     \\");

        System.out.println(
            "          K       S");

        System.out.println(
            "          |       |");

        System.out.println(
            "         6|      7|");

        System.out.println(
            "          |       |");

        System.out.println(
            "          M---8---Y");

        System.out.println(
            "          |");

        System.out.println(
            "         4|");

        System.out.println(
            "          |");

        System.out.println(
            "          H");

        // TIME COMPLEXITY
        System.out.println(
            "\nTime Complexity");

        System.out.println(
            "Kruskal Algorithm : O(E log E)");
    }
}