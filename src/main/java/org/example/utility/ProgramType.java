package org.example.utility;

import org.example.codeExperiment.*;
import org.example.interfaces.CodeSnippet;

import java.util.function.Supplier;

public enum ProgramType {

    LONGEST_SUBSTRING(1, () -> new LongestSubstring("eceb", 2)),
    LONGEST_CONSECUTIVE_SEQ(2, () -> new LongestConsecutiveSequence(new int[]{100,4,200,1,3,2})),
    LONGEST_SUBSTRING_BY_K_REPLACEMENT(3, () -> new LongestSubstringByKReplacement("AABABBA",1)),
    LONGEST_SUBSTRING_WITHOUT_REPEATING_CHARACTERS(4, () -> new LongestSubstringWithoutRepeatingCharacters("abcbde")),
    MAXIMUM_SUM_SUBARRAY(5, () -> new MaximumSumSubArray(new int[]{2,1,5,1,3,2},3)),
    TOP_K_FREQUENT_ELEMENTS(6, () -> new KFrequentElements(new int[]{1,2,3,1,4,3,4,3,4,4},2)),
    K_CLOSEST_ELEMENTS(7, () -> new KClosestElements(new int[][]{{3,3}, {5,-1}, {-2,4}}, 2));



    public final int code ;
    public final Supplier<CodeSnippet> supplier;
    ProgramType(int code, Supplier<CodeSnippet> supplier){
        this.code = code;
        this.supplier = supplier;
    }

    public static ProgramType fromCode(int code) {
        for (ProgramType type : values()) {
            if (type.code == code) {
                return type;
            }
        }
        return null;
    }

    public CodeSnippet create() {
        return supplier.get();
    }
}
