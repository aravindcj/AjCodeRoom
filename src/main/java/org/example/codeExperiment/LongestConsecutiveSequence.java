package org.example.codeExperiment;

import org.example.interfaces.CodeSnippet;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence implements CodeSnippet {

    int[] numbs ;
/**
 * Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.
 * @input Input: numbs = [100,4,200,1,3,2]
 * @output Output: 4
 **/
 public LongestConsecutiveSequence(int[] numbs){
        this.numbs = numbs;
    }

    @Override
    public Object BruteForceApproach() {
        Arrays.sort(numbs);
        int count = 1;
        int max = 1;
        for(int i =1; i<numbs.length; i++){
            if(numbs[i-1] == numbs[i]){
                continue;
            }
            if(numbs[i-1]+1 == numbs[i]){
                count++;
            }else{
                count = 1;
            }
            max =Math.max(max, count);
        }
        return max;
    }

    @Override
    public Object OptimalSolution() {
        Set<Integer> numSet = new HashSet<>();
        int count = 1;
        int max = 0;

        for(int num : numbs){
            numSet.add(num);
        }

        for(int curr : numSet){
            count = 1;
            if(!numSet.contains(curr-1)){
                while(numSet.contains(curr+1)){
                    curr += 1;
                    count++;
                }
            }
            max = Math.max(max, count);
        }
        return max;
    }

    @Override
    public Object OptimalSolutionPro() {
        return null;
    }
}
