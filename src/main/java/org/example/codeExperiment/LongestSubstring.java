package org.example.codeExperiment;

import org.example.interfaces.CodeSnippet;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class LongestSubstring implements CodeSnippet {
    String str;
    int k;


    public LongestSubstring(String str, int k) {
        this.str = str;
        this.k = k;
    }

    @Override
    public Object BruteForceApproach() {
        int max = 0;
        for (int i =0;i<str.length() ;i++ ){
            Set<Character> arr = new HashSet<>();
            for(int j =i; j<str.length(); j++){
                char c = str.charAt(j);
                arr.add(c);
                if(arr.size() > k){
                    break;
                }
                int len = j-i+1;
                max = Math.max(max,len);
            }
        }

        return max;
    }

    @Override
    public Object OptimalSolution() {
        //eceb //2
        //Sliding window dynamic Approach

        int l =0;
        int r =0;
        int max = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        while(r<str.length()){
            map.put(str.charAt(r), map.getOrDefault(str.charAt(r),0)+1);
            while (map.size() > k){
                map.put(str.charAt(l), map.getOrDefault(str.charAt(l),0)-1);
                if (map.get(str.charAt(l)) == 0){
                    map.remove(str.charAt(l));
                }
                l++;
            }
            max = Math.max(max, r-l+1);
          r++;
        }


        return max;
    }

    @Override
    public Object OptimalSolutionPro() {
        return null;
    }
}
