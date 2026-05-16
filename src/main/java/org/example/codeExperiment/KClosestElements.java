package org.example.codeExperiment;

import org.example.interfaces.CodeSnippet;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class KClosestElements implements CodeSnippet {

    private int[][] arr ;
    private int k;

    /**
     * Gives K closest elements or distance from the origin in an array uses Heap/PriorityQueue Approach
     * @param arr, k
     * @input points =  [[3,3], [5,-1], [-2,4]] k = 2
     * Distances = [3,3]   → 18
     *             [5,-1]  → 26
     *             [-2,4]  → 20
     * @output [[3,3], [-2,4]]
     * **/
    public KClosestElements(int[][] arr, int k){
        this.arr = arr;
        this.k = k;
    }

    @Override
    public Object BruteForceApproach() {
        return null;
    }

    @Override
    public Object OptimalSolution() {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> (b[0]*b[0] + b[1]*b[1]) - (a[0]*a[0] + a[1]*a[1])
        );

        for (int[] point : arr) {
            pq.add(point);
            if (pq.size() > k) {
                pq.poll();
            }
        }

        return new ArrayList<>(pq);
    }

    @Override
    public Object OptimalSolutionPro() {
        return null;
    }
}
