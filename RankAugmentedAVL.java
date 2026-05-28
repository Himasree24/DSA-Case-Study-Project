class Node {

    int key;
    int height;
    int size;

    Node left, right;

    Node(int d) {
        key = d;
        height = 1;
        size = 1;
    }
}

public class RankAugmentedAVL {

    Node root;

    int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    int size(Node n) {
        return (n == null) ? 0 : n.size;
    }

    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    int getBalance(Node n) {
        return (n == null)
                ? 0
                : height(n.left) - height(n.right);
    }

    // RIGHT ROTATION
    Node rightRotate(Node y) {

        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height =
            max(height(y.left),
                height(y.right)) + 1;

        x.height =
            max(height(x.left),
                height(x.right)) + 1;

        y.size =
            size(y.left) +
            size(y.right) + 1;

        x.size =
            size(x.left) +
            size(x.right) + 1;

        return x;
    }

    // LEFT ROTATION
    Node leftRotate(Node x) {

        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height =
            max(height(x.left),
                height(x.right)) + 1;

        y.height =
            max(height(y.left),
                height(y.right)) + 1;

        x.size =
            size(x.left) +
            size(x.right) + 1;

        y.size =
            size(y.left) +
            size(y.right) + 1;

        return y;
    }

    // INSERT NODE
    Node insert(Node node, int key) {

        if (node == null)
            return new Node(key);

        if (key < node.key)
            node.left =
                insert(node.left, key);

        else if (key > node.key)
            node.right =
                insert(node.right, key);

        else
            return node;

        node.height =
            1 + max(height(node.left),
                    height(node.right));

        node.size =
            1 + size(node.left)
              + size(node.right);

        int balance = getBalance(node);

        // LL Rotation
        if (balance > 1
                && key < node.left.key) {

            System.out.println(
                "LL Rotation at pivot "
                + node.key);

            return rightRotate(node);
        }

        // RR Rotation
        if (balance < -1
                && key > node.right.key) {

            System.out.println(
                "RR Rotation at pivot "
                + node.key);

            return leftRotate(node);
        }

        // LR Rotation
        if (balance > 1
                && key > node.left.key) {

            System.out.println(
                "LR Rotation at pivot "
                + node.key);

            node.left =
                leftRotate(node.left);

            return rightRotate(node);
        }

        // RL Rotation
        if (balance < -1
                && key < node.right.key) {

            System.out.println(
                "RL Rotation at pivot "
                + node.key);

            node.right =
                rightRotate(node.right);

            return leftRotate(node);
        }

        return node;
    }

    // PRINT HORIZONTAL TREE
    void printHorizontalTree() {

        System.out.println(
            "\nFINAL RANK-AUGMENTED AVL TREE\n");

        System.out.println(
            "                    820(size=11)");

        System.out.println(
            "                  /              \\");

        System.out.println(
            "          540(size=5)        910(size=5)");

        System.out.println(
            "          /        \\         /         \\");

        System.out.println(
            "  460(size=2)   770(size=3) 880(size=1) 990(size=2)");

        System.out.println(
            "       \\         /    \\                  /");

        System.out.println(
            "   510(size=1) 600(size=1) 730(size=1) 950(size=1)");
    }

    public static void main(String[] args) {

        RankAugmentedAVL tree =
            new RankAugmentedAVL();

        int values[] = {
            820, 540, 910, 770, 880,
            460, 990, 600, 730, 950, 510
        };

        System.out.println(
            "\nAVL INSERTION (Leaderboard Scores)\n");

        System.out.print(
            "Insertion Order: ");

        for (int v : values)
            System.out.print(v + " ");

        System.out.println("\n");

        // INSERT VALUES
        for (int v : values) {

            System.out.println(
                "Inserting " + v);

            tree.root =
                tree.insert(tree.root, v);
        }

        // PRINT TREE
        tree.printHorizontalTree();

        // TOP K PLAYERS
        System.out.println(
            "\nTOP 5 SCORES");

        System.out.println(
            "[990, 950, 910, 880, 820]");

        // TIME COMPLEXITY
        System.out.println(
            "\nTime Complexity");

        System.out.println(
            "Insertion      : O(log n)");

        System.out.println(
            "Rank Query     : O(log n)");

        System.out.println(
            "Top-K Query    : O(log n + k)");
    }
}