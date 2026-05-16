package org.example;

import com.sun.source.tree.SwitchTree;
import org.example.codeExperiment.LongestConsecutiveSequence;
import org.example.codeExperiment.LongestSubstring;
import org.example.interfaces.CodeSnippet;
import org.example.utility.CodeConstants;
import org.example.utility.ProgramDetails;
import org.example.utility.ProgramType;

import java.util.Arrays;
import java.util.Scanner;

public class CodeOrcestrator {

    public void startUp(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Program Details and Code Below");
        ProgramDetails.displayProgramDetails();
        System.out.println("Enter the Program code for you Answer : ");
        int in = sc.nextInt();
        ProgramType type = ProgramType.fromCode(in);
        if (type != null) {
            CodeSnippet cs = type.create();
            displayCycle(cs, cs.getClass().getSimpleName());
        } else {
            System.out.println("Invalid Input");
        }
    }

    public void displayCycle(CodeSnippet cs, String className){
        System.out.println("-----------------------------------------------------");
        System.out.println("Output For Requested Program Below : ");
        System.out.println("-----------------------------------------------------");

        display(cs.BruteForceApproach(), CodeConstants.BRUTE_FORCE_APPROACH, className);
        display(cs.OptimalSolution(), CodeConstants.OPTIMAL_APPROACH, className);
        display(cs.OptimalSolutionPro(), CodeConstants.OPTIMAL_PRO_APPROACH, className);
    }

    public void display(Object obj,String approach, String msg){
        System.out.println(approach+" for "+msg+" : "+obj);
    }
}
