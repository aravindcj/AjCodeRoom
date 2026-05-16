package org.example.codeExperiment;

import org.example.interfaces.CodeSnippet;

public class LongestSubstringWithoutRepeatingCharacters implements CodeSnippet {

    private final String str;

    /**
     * Gives length of longest substring Without repeating Characters
     * @param str
     * @input str = "abcbde"
     * @output cbde
     * **/
    public LongestSubstringWithoutRepeatingCharacters(String str) {
        this.str = str;
    }

    @Override
    public Object BruteForceApproach() {
        int n = str.length();
        int max = Integer.MIN_VALUE;
        String result = new String();
        for(int i=0; i<n; i++){
            for(int j =i; j<n;j++){
                if (isDuplicate(i,j,str)){
                    if(j-i+1 > max){
                        max = j-i+1;
                        result = str.substring(i,j+1);
                    }
                }
            }
        }
        return result;
    }

    public static Boolean isDuplicate(int strt, int end, String str){
        boolean[] arr = new boolean[256];
        for(int k =strt; k<=end; k++){
            int c = str.charAt(k);
            if(arr[c]){
                return false;
            }
            arr[c] = true;
        }
        return true;
    }

    @Override
    public Object OptimalSolution() {
        int l = 0;
        int r = 0;
        int n = str.length();
        int max = Integer.MIN_VALUE;
        String result = "";
        boolean[] arr = new boolean[256];
        for(r=0; r<n; r++){
            int c = str.charAt(r);
            while(arr[c]){
                int ch = str.charAt(l);
                arr[ch] = false;
                l++;
            }
            int ln = r-l+1;
            if(ln > max){
                max = ln;
                result = str.substring(l, r+1);
            }
            arr[c] = true;
        }
        return result;
    }

    @Override
    public Object OptimalSolutionPro() {
        return null;
    }
}
