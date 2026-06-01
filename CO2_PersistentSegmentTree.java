import java.util.*;

class Node {

    long sum;
    Node left, right;

    Node(long s, Node l, Node r) {
        sum = s;
        left = l;
        right = r;
    }
}

public class CO2_PersistentSegmentTree {

    static Node build(int[] arr, int lo, int hi) {

        if (lo == hi)
            return new Node(arr[lo], null, null);

        int mid = (lo + hi) / 2;

        Node l = build(arr, lo, mid);
        Node r = build(arr, mid + 1, hi);

        return new Node(l.sum + r.sum, l, r);
    }

    static Node update(
            Node node,
            int lo,
            int hi,
            int idx,
            long val
    ) {

        if (lo == hi)
            return new Node(val, null, null);

        int mid = (lo + hi) / 2;

        if (idx <= mid) {

            Node newLeft =
                    update(node.left, lo, mid, idx, val);

            return new Node(
                    newLeft.sum + node.right.sum,
                    newLeft,
                    node.right
            );
        }

        else {

            Node newRight =
                    update(node.right, mid + 1, hi, idx, val);

            return new Node(
                    node.left.sum + newRight.sum,
                    node.left,
                    newRight
            );
        }
    }

    static long range(
            Node node,
            int lo,
            int hi,
            int l,
            int r
    ) {

        if (r < lo || hi < l)
            return 0;

        if (l <= lo && hi <= r)
            return node.sum;

        int mid = (lo + hi) / 2;

        return range(node.left, lo, mid, l, r)
                +
                range(node.right, mid + 1, hi, l, r);
    }

    public static void main(String[] args) {

        System.out.println("=== Amazon Inventory using Persistent Segment Tree ===");

        int[] arr = {12,7,25,18,9,14,6,30};

        System.out.println("\n[Step 1] Initial stock:");
        System.out.println("12 7 25 18 9 14 6 30");

        Node v0 = build(arr,0,7);

        System.out.println("\n[Step 2] Update:");
        System.out.println("stock[3] += 50");

        Node v1 = update(v0,0,7,2,75);

        System.out.println("\n[Step 3] Update:");
        System.out.println("stock[6] -= 4");

        Node v2 = update(v1,0,7,5,10);

        System.out.println("\n[Step 4] Range Sum [2..5]");

        System.out.println("Version 0 = " + range(v0,0,7,2,5));
        System.out.println("Version 1 = " + range(v1,0,7,2,5));
        System.out.println("Version 2 = " + range(v2,0,7,2,5));

        System.out.println("\nTime Complexity:");
        System.out.println("Update: O(log n)");
        System.out.println("Query: O(log n)");
    }
}
