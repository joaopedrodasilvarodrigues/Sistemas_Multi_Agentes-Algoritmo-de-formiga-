import java.util.*;

public class Ant {
    int n;
    int[] tour;
    boolean[] visited;
    double tourLength;

    public Ant(int n) {
        this.n = n;
        tour = new int[n];
        visited = new boolean[n];
        tourLength = 0;
    }

    public void init() {
        Arrays.fill(visited, false);
        tourLength = 0;

        int start = new Random().nextInt(n);
        tour[0] = start;
        visited[start] = true;
    }
}
