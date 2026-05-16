package org.example.codeExperiment;

import org.example.interfaces.CodeSnippet;

public class MaximumSumSubArray implements CodeSnippet {
    private final int[] arr;
    private final int k;
    /**
     * Gives Maximum Sum in any of the Sub Array
     * @param arr,k
     * @input arr = {2,1,5,1,3,2}, k = 3
     * @output 9
     * **/
    public MaximumSumSubArray(int[] arr, int k) {
        this.arr = arr;
        this.k = k;
    }

    @Override
    public Object BruteForceApproach() {
        return null;
    }

    @Override
    public Object OptimalSolution() {
        if(arr.length <= k){
            return -1;
        }
        int max = 0;
        for(int j = 0; j<k; j++){
            max += arr[j];
        }

        int l = 0;
        int sum = max;
        for(int r =2; r<arr.length-1; r++){

            sum = sum - arr[l] + arr[r+1];

            if(sum > max){
                max = sum;
            }
            l++;
        }

        return max;
    }

    @Override
    public Object OptimalSolutionPro() {
        return null;
    }
}
