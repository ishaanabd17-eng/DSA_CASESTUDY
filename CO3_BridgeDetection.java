import java.util.*;

public class CO3_BridgeDetection {

    static Map<String,List<String>> graph =
            new HashMap<>();

    static Map<String,Integer> disc =
            new HashMap<>();

    static Map<String,Integer> low =
            new HashMap<>();

    static int timer = 0;

    static List<String> bridges =
            new ArrayList<>();

    static void dfs(String u,String parent){

        disc.put(u,timer);
        low.put(u,timer);

        timer++;

        for(String v:graph.get(u)){

            if(v.equals(parent))
                continue;

            if(!disc.containsKey(v)){

                dfs(v,u);

                low.put(
                        u,
                        Math.min(low.get(u),low.get(v))
                );

                if(low.get(v)>disc.get(u))
                    bridges.add(u+" - "+v);

            } else {

                low.put(
                        u,
                        Math.min(low.get(u),disc.get(v))
                );
            }
        }
    }

    public static void main(String[] args){

        System.out.println("=== Power Grid Audit using Tarjan DFS ===");

        graph.put("A",Arrays.asList("B","C"));
        graph.put("B",Arrays.asList("A","C"));
        graph.put("C",Arrays.asList("A","B","D"));
        graph.put("D",Arrays.asList("C","E"));
        graph.put("E",Arrays.asList("D"));

        System.out.println("\n[Step 1] Graph nodes:");
        System.out.println("A B C D E");

        System.out.println("\n[Step 2] DFS traversal started");

        dfs("A",null);

        System.out.println("\n[Step 3] Bridges found:");

        for(String b:bridges)
            System.out.println(b);

        System.out.println("\nTime Complexity:");
        System.out.println("DFS: O(V+E)");
    }
}