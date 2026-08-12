package org.example.codeExperiment;

import org.example.interfaces.CodeSnippet;

import java.util.HashMap;
import java.util.Map;


public class LongestSubstringByKReplacement implements CodeSnippet {
    String str;
    int k;

    /**
     * Gives length of longest repeating substring By Replacing k distinct character
     * Given a string s and an integer k, you can replace at most k characters.
     * Return the length of the longest substring containing the same letter after performing at most k replacements.
     * @param str, k
     * @input s = "AABABBA" k = 1
     * @output 4
     * **/
    public LongestSubstringByKReplacement(String str, int k) {
        this.str = str;
        this.k = k;
    }

    @Override
    public Object BruteForceApproach() {
        return null;
    }

    @Override
    public Object OptimalSolution() {
        int[] freq = new int[26];
        int l =0;
        int maxFreq = 0;
        int maxLength =0;
        for (int r =0; r<str.length(); r++){
            char c = str.charAt(r);
            freq[c-'A']++;
            maxFreq = Math.max(maxFreq, freq[c - 'A']);
            while ((r-l+1) - maxFreq > k){
                int ch = str.charAt(l);
                freq[ch - 'A']--;
                l++;
            }
            maxLength = Math.max(maxLength, r-l+1);
        }

        return maxLength;
    }

    @Override
    public Object OptimalSolutionPro() {
        //BinarySearch Answer Approach
        // AABABBA
        int lo = 1;
        int hi = str.length();
        int ans = 0;
        while (lo <= hi){
            int mid = lo +(hi-lo)/2;
            if(checkSubString(mid,str)){
                lo = mid+1;
                ans = mid;
            }else {
                hi = mid -1;
            }
        }
        return ans;
    }

    private boolean checkSubString(int windowSize, String str) {
        int maxFreq = 0;
        int[] freq = new int[26];
        for(int i =0; i<windowSize; i++){
            freq[str.charAt(i)-'A']++;
            maxFreq = Math.max(maxFreq,freq[str.charAt(i)-'A']);
            if (windowSize - maxFreq <= k)
                return true;
        }
        int l =0;
        for (int r = windowSize; r< str.length();r++){
            char chl = str.charAt(l);
            char chr = str.charAt(r);
            freq[chl-'A']--;
            freq[chr-'A']++;
            maxFreq = Math.max(maxFreq,freq[chr-'A']);
            l++;
            if (windowSize - maxFreq <=k)
                return true;
        }

        return false;
    }
}
