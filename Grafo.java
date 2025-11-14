public class Grafo {
    
    int n; 
    double[][] distance;
    double[][] pheromone;

    public Grafo(double[][] distance) {
        this.distance = distance;
        this.n = distance.length;

        pheromone = new double[n][n];

        // inicia feromônios com valor inicial
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                pheromone[i][j] = 1.0;
            }
        }
    }
}
