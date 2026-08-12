package org.example;

import com.sun.source.tree.SwitchTree;
import org.example.codeExperiment.LongestConsecutiveSequence;
import org.example.codeExperiment.LongestSubstring;
import org.example.interfaces.CodeSnippet;
import org.example.utility.CodeConstants;
import org.example.utility.ProgramDetails;
import org.example.utility.ProgramType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.Scanner;

public class CodeOrcestrator {

    Logger logger = LoggerFactory.getLogger(CodeOrcestrator.class);

    public void startUp(){
        Scanner sc = new Scanner(System.in);
        logger.info("Program Details and Code Below");
        ProgramDetails.displayProgramDetails();
        logger.info("Enter the Program code for you Answer : ");
        int in = sc.nextInt();
        ProgramType type = ProgramType.fromCode(in);
        if (type != null) {
            CodeSnippet cs = type.create();
            displayCycle(cs, cs.getClass().getSimpleName());
        } else {
            logger.info("Invalid Input");
        }
    }

    public void displayCycle(CodeSnippet cs, String className){
        logger.info("-----------------------------------------------------");
        logger.info("Output For Requested Program Below : ");
        logger.info("-----------------------------------------------------");

        display(cs.BruteForceApproach(), CodeConstants.BRUTE_FORCE_APPROACH, className);
        display(cs.OptimalSolution(), CodeConstants.OPTIMAL_APPROACH, className);
        display(cs.OptimalSolutionPro(), CodeConstants.OPTIMAL_PRO_APPROACH, className);
    }

    public void display(Object obj,String approach, String msg){
        logger.info("[{}] for {} : {}",approach,msg,obj);
    }
}
