package org.example.utility;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class ProgramDetails {
    private ProgramDetails() {
    }

    public static void displayProgramDetails(){
        Logger logger = LoggerFactory.getLogger(ProgramDetails.class);
        String str = """ 
                        1. Longest substring with at most K distinct characters
                        2. Longest Consecutive Sequence (Pattern : Starting consecutive number detention)
                        3. Longest repeating Characters with k replacement
                        4. Longest Substring Without Repeating Characters
                        5. Maximum Sum In k sub array
                        6. Top k frequent Elements in an array
                        7. K closest elements in an array
                """;
        logger.info(str);

    }
}
