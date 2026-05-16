package org.example.codeExperiment;

import org.example.interfaces.CodeSnippet;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

//Using Heap/PriorityQueue Approach
public class KFrequentElements implements CodeSnippet {
     private int[] arr;
     private int k;

    /**
     * Gives K MOST frequent elements in an array uses Heap/PriorityQueue Approach
     * @param arr, k
     * @input arr = {1,2,3,1,4,3,4,3,4,4} k = 2
     * @output 3,4
     * **/
     public KFrequentElements(int[] arr, int k){
         this.arr=arr;
         this.k = k;
     }


    @Override
    public Object BruteForceApproach() {
        return null;
    }

    @Override
    public Object OptimalSolution() {

            PriorityQueue<int[]> pq = new PriorityQueue<>(
                    (a, b) -> a[1] - b[1]
            );

            Map<Integer, Integer> fq = new HashMap<>();

            // Step 1: frequency map
            for (int num : arr) {
                fq.put(num, fq.getOrDefault(num, 0) + 1);
            }

            // Step 2: iterate over map (IMPORTANT)
            for (int num : fq.keySet()) {

                pq.add(new int[]{num, fq.get(num)});

                if (pq.size() > k) {
                    pq.poll();
                }
            }

            // Step 3: build result
            int[] ans = new int[k];
            int i = 0;

            while (!pq.isEmpty()) {
                ans[i++] = pq.poll()[0]; // take element, not freq
            }

            return ans;
    }

    @Override
    public Object OptimalSolutionPro() {
        return null;
    }
}
