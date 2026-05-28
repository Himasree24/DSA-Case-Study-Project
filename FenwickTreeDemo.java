public class FenwickTreeDemo {

    static int BIT[] = new int[16];
    static int spend[] = {
        0,
        1200, 800, 0, 2400, 1500,
        600, 0, 0, 3500, 0,
        1100, 950, 700, 0, 0
    };

    // UPDATE OPERATION
    static void update(int index, int value, int n) {

        while (index <= n) {

            BIT[index] += value;

            index += index & (-index);
        }
    }

    // PREFIX SUM
    static int prefixSum(int index) {

        int sum = 0;

        while (index > 0) {

            sum += BIT[index];

            index -= index & (-index);
        }

        return sum;
    }

    // RANGE SUM
    static int rangeSum(int left, int right) {

        return prefixSum(right)
             - prefixSum(left - 1);
    }

    // PRINT BIT ARRAY
    static void printBIT(int n) {

        System.out.println(
            "\nFINAL BIT ARRAY\n");

        for (int i = 1; i <= n; i++) {

            System.out.println(
                "bit[" + i + "] = "
                + BIT[i]);
        }
    }

    public static void main(String[] args) {

        int n = 15;

        System.out.println(
            "\nHDFC NETBANKING — FENWICK TREE\n");

        // BUILD BIT
        for (int i = 1; i <= n; i++) {

            update(i, spend[i], n);
        }

        printBIT(n);

        // QUERY
        int result = rangeSum(5, 12);

        System.out.println(
            "\nQUERY: Total Spend Jan 5–12");

        System.out.println(
            "Range Sum = ₹ " + result);

        // PREFIX DETAILS
        System.out.println(
            "\nprefix(12) = bit[12] + bit[8]");

        System.out.println(
            "5550 + 6500 = 12050");

        System.out.println(
            "\nprefix(4) = bit[4]");

        System.out.println(
            "4400");

        System.out.println(
            "\nFinal Answer:");

        System.out.println(
            "12050 - 4400 = ₹ 7650");

        // TIME COMPLEXITY
        System.out.println(
            "\nTime Complexity");

        System.out.println(
            "Point Update : O(log n)");

        System.out.println(
            "Range Query  : O(log n)");
    }
}