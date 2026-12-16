package blatt34;

import blatt32.aufgabe03.Graph;
import schgraphs.SchGraphs;

import java.util.ArrayList;

public class Dijkstra {

    public static int getShortest(ArrayList<Integer> L, int[][] wege) {
        int min = Integer.MAX_VALUE;
        int node = -1;
        for (int i = 0; i < L.size(); i++) {
            int look = L.get(i);
            if (wege[look][0] < min) {
                node = look;
                min = wege[look][0];
            }
        }
        return node;
    }

    public static int[][] dijkstra(Graph g, int start) {
        if (start < 0 || start >= g.size() || g == null) {
            throw new IllegalArgumentException();
        }

        //0.
        int[][] wege = new int[g.size()][2];
        boolean[] visited = new boolean[g.size()];

        for (int i = 0; i < g.size(); i++) {
            wege[i][0] = Integer.MAX_VALUE; //Unendlich
            wege[i][1] = -1; //Noch kein Vorgänger
            visited[i] = false;
        }

        //Initialisiere Startknoten
        wege[start][0] = 0;
        wege[start][1] = start;

        ArrayList<Integer> L = new ArrayList<Integer>();
        L.add(start);

        while (!L.isEmpty()) {
            Integer x = getShortest(L, wege);

            L.remove(x);
            visited[x] = true;

            int[] neighbours = g.getNeighbours(x);
            for (int j = 0; j < neighbours.length; j++) {
                Integer y = neighbours[j];
                if (visited[y] == false) {
                    L.add(y);
                }
                int alt = wege[y][0];
                int neu = wege[x][0] + g.getAdjacencyMatrix()[x][y];
                if (neu < alt) {
                    wege[y][0] = neu;
                    wege[y][1] = x;
                }
            }
        }

        return wege;
    }

    public static int[][] dijkstraAnimated(Graph g, int start) {
        if (start < 0 || start >= g.size() || g == null) {
            throw new IllegalArgumentException();
        }

        SchGraphs sg = new SchGraphs();
        sg.step(g.getAdjacencyMatrix());


        //0.
        int[][] wege = new int[g.size()][2];
        boolean[] visited = new boolean[g.size()];

        for (int i = 0; i < g.size(); i++) {
            wege[i][0] = Integer.MAX_VALUE; //Unendlich
            wege[i][1] = -1; //Noch kein Vorgänger
            visited[i] = false;
        }

        //Initialisiere Startknoten
        wege[start][0] = 0;
        wege[start][1] = start;



        ArrayList<Integer> L = new ArrayList<Integer>();
        L.add(start);

        while (!L.isEmpty()) {
            Integer x = getShortest(L, wege);

            if (visited[x] == false) {
                sg.colorNode(x,'c');
                //Update all the ways...
                sg.step(g.getAdjacencyMatrix());
            }


            L.remove(x);
            visited[x] = true;

            int[] neighbours = g.getNeighbours(x);
            for (int j = 0; j < neighbours.length; j++) {
                Integer y = neighbours[j];




                if (visited[y] == false) {
                    sg.colorEdge(x,y,'r',false);
                    sg.step(g.getAdjacencyMatrix());
                    L.add(y);
                }
                int alt = wege[y][0];
                int neu = wege[x][0] + g.getAdjacencyMatrix()[x][y];
                if (neu < alt) {
                    wege[y][0] = neu;
                    wege[y][1] = x;
                }
            }
            resetGraph(sg,g,visited,wege);
            sg.step(g.getAdjacencyMatrix());


        }

        sg.start();

        return wege;
    }

    public static void resetGraph(SchGraphs sg, Graph g, boolean[] visited, int[][] wege) {
        //Reset
        int[][] adj = g.getAdjacencyMatrix();
        for (int x = 0; x < g.size(); x++) {
            for (int y = 0; y < g.size(); y++) {
                if (adj[x][y] > 0) {
                    sg.colorEdge(x,y,'b',false);
                    if (visited[y] == true || visited[x] == true) {
                        sg.colorEdge(x,y,'r',false);
                        if (wege[x][1] == y || wege[y][1] == x) {
                            sg.colorEdge(x,y,'c',false);
                        }
                    }
                }
            }
        }

        //Nach Reset...
        //Alle bereits besuchten Knoten und ihre Nachbaren Rot.


        //Danach alle genommenen Wege blau
    }

}

