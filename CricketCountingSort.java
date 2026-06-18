import java.util.*;

class Delivery {
    int over;
    int ball;

    Delivery(int over, int ball) {
        this.over = over;
        this.ball = ball;
    }

    @Override
    public String toString() {
        return "(" + over + "," + ball + ")";
    }
}

public class CricketCountingSort {

    // Stable counting sort by OVER
    static Delivery[] countingSortByOver(Delivery[] arr) {

        int K = 49;

        int[] count = new int[K + 1];

        for (Delivery d : arr)
            count[d.over]++;

        for (int i = 1; i <= K; i++)
            count[i] += count[i - 1];

        Delivery[] out = new Delivery[arr.length];

        for (int i = arr.length - 1; i >= 0; i--) {
            Delivery d = arr[i];
            out[--count[d.over]] = d;
        }

        return out;
    }

    // Stable counting sort by BALL
    static Delivery[] countingSortByBall(Delivery[] arr) {

        int K = 6;

        int[] count = new int[K + 1];

        for (Delivery d : arr)
            count[d.ball]++;

        for (int i = 1; i <= K; i++)
            count[i] += count[i - 1];

        Delivery[] out = new Delivery[arr.length];

        for (int i = arr.length - 1; i >= 0; i--) {
            Delivery d = arr[i];
            out[--count[d.ball]] = d;
        }

        return out;
    }

    public static void main(String[] args) {

        Delivery[] deliveries = {
                new Delivery(2,4),
                new Delivery(1,1),
                new Delivery(3,6),
                new Delivery(1,5),
                new Delivery(2,2),
                new Delivery(3,1),
                new Delivery(1,3),
                new Delivery(2,6),
                new Delivery(3,4),
                new Delivery(1,2)
        };

        System.out.println("Original Input:");
        for(Delivery d : deliveries)
            System.out.print(d + " ");

        Delivery[] byBall = countingSortByBall(deliveries);

        System.out.println("\n\nAfter Stable Sort by Ball:");
        for(Delivery d : byBall)
            System.out.print(d + " ");

        Delivery[] finalSorted = countingSortByOver(byBall);

        System.out.println("\n\nFinal Sorted Order:");
        for(Delivery d : finalSorted)
            System.out.print(d + " ");
    }
}