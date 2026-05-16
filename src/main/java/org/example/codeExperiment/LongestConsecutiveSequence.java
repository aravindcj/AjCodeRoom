package org.example.codeExperiment;

import org.example.interfaces.CodeSnippet;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence implements CodeSnippet {

    int[] nums ;

    public LongestConsecutiveSequence(int[] nums){
        this.nums = nums;
    }

    @Override
    public Object BruteForceApproach() {
        Arrays.sort(nums);
        int count = 1;
        int max = 1;
        for(int i =1; i<nums.length; i++){
            if(nums[i-1] == nums[i]){
                continue;
            }
            if(nums[i-1]+1 == nums[i]){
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

        for(int num : nums){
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
