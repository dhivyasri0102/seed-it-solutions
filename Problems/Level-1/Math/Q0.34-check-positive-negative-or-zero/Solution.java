/**
 * Problem: Q0.34 - Check Positive, Negative, or Zero
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, programming
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-16
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        if(a>0){
            System.out.println("Positive");
        }
        else if(a<0){
            System.out.println("Negative");
        }
        else{
            System.out.println("Zero");
        }
        
        
        
    }
}
