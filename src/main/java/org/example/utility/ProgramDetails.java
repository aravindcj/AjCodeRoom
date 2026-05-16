package org.example.utility;

public class ProgramDetails {
    public static void displayProgramDetails(){
        System.out.printf(new StringBuilder()
                .append("1. Longest substring with at most K distinct characters \n")
                .append("2. Longest Consecutive Sequence (Pattern : Starting consecutive number detention) \n")
                .append("3. Longest repeating Characters with k replacement \n")
                .append("4. Longest Substring Without Repeating Characters \n")
                .append("5. Maximum Sum In k sub array \n")
                .append("6. Top k frequent Elements in an array \n")
                .append("7. K closest elements in an array \n")
                .toString());
    }
}
