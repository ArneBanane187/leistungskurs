package blatt34;

import blatt32.aufgabe03.Graph;

public class MainDijkstra {
    public static void createGraph() {
        Graph graph = new Graph(26);
        graph.addEdge(0, 1,1);
        graph.addEdge(0, 2,5);
        graph.addEdge(0,3,4);
        graph.addEdge(1,2,3);
        graph.addEdge(2,3,6);
        graph.addEdge(3,28,7);
        graph.exportGraph("graph11");

    }

    public static void main(String[] args) {
        Graph g = new Graph();
        //createGraph();
        g.importGraph("graph08");

        //g.importGraph("graph10");

        //g.importGraph("graph08");
        //System.out.println(g.size());

        int[][] wege = Dijkstra.dijkstraAnimated(g, 0);

        for (int i = 0; i < wege.length; i++) {
            System.out.print(i + "\t");
        }
        System.out.println();
        System.out.println("Distanz zu:");
        for (int i = 0; i < wege.length; i++) {
            System.out.print(wege[i][0] + "\t");
        }
        System.out.println();
        System.out.println("Vorgaenger zu:");
        for (int i = 0; i < wege.length; i++) {
            System.out.print(wege[i][1] + "\t");
        }
        System.out.println();


    }
}
