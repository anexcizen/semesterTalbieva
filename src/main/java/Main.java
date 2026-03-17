import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


public class Main {
    public static void main(String args[]) {

        if (!new File("results").exists()) {
            new File("results").mkdir();
        }

        try (FileWriter file = new FileWriter("results/result1.csv")) {
            file.write("количество вершин; время; количество итераций; зациклен отрицателльный граф\n");

            for (int v = 100; v <= 10000; v += 150) {
                Graph graph = Graph.buildGraph(v);
                graph.levitAlgorithm(0);

                file.write(v + "; " + graph.getTime() + "; " + graph.getIteration() + "; " + graph.getFlagNegativeCycle() + "\n");
                System.out.println(v + " " + graph.getTime() + " " + graph.getIteration() + " " + graph.getFlagNegativeCycle());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
