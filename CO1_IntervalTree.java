import java.util.*;

class IntervalNode {
    int start, end, maxEnd;
    String id;
    IntervalNode left, right;

    IntervalNode(String id, int s, int e) {
        this.id = id;
        start = s;
        end = e;
        maxEnd = e;
    }
}

public class CO1_IntervalTree {

    static IntervalNode insert(IntervalNode root, String id, int s, int e) {

        if (root == null)
            return new IntervalNode(id, s, e);

        if (s < root.start)
            root.left = insert(root.left, id, s, e);
        else
            root.right = insert(root.right, id, s, e);

        root.maxEnd = Math.max(
                root.end,
                Math.max(
                        root.left == null ? Integer.MIN_VALUE : root.left.maxEnd,
                        root.right == null ? Integer.MIN_VALUE : root.right.maxEnd
                )
        );

        return root;
    }

    static boolean overlap(int a, int b, int c, int d) {
        return a <= d && c <= b;
    }

    static void search(
            IntervalNode node,
            int lo,
            int hi,
            List<String> ans
    ) {

        if (node == null) return;

        if (node.left != null && lo <= node.left.maxEnd)
            search(node.left, lo, hi, ans);

        if (overlap(node.start, node.end, lo, hi))
            ans.add(node.id + " [" + node.start + "," + node.end + "]");

        if (node.start <= hi)
            search(node.right, lo, hi, ans);
    }

    public static void main(String[] args) {

        System.out.println("=== Cloud Server Log Monitoring using Interval Tree ===");

        System.out.println("\n[Step 1] Inserting intervals:");

        System.out.println("S1 -> [2,6]");
        System.out.println("S2 -> [4,8]");
        System.out.println("S3 -> [7,10]");
        System.out.println("S4 -> [1,3]");
        System.out.println("S5 -> [5,9]");

        IntervalNode root = null;

        root = insert(root, "S1", 2, 6);
        root = insert(root, "S2", 4, 8);
        root = insert(root, "S3", 7, 10);
        root = insert(root, "S4", 1, 3);
        root = insert(root, "S5", 5, 9);

        System.out.println("\n[Step 2] Query interval:");
        System.out.println("[4,7]");

        List<String> ans = new ArrayList<>();

        search(root, 4, 7, ans);

        System.out.println("\n[Step 3] Overlapping intervals:");

        for (String x : ans)
            System.out.println(x);

        System.out.println("\nTime Complexity:");
        System.out.println("Insert: O(log n)");
        System.out.println("Query: O(log n + k)");
    }
}