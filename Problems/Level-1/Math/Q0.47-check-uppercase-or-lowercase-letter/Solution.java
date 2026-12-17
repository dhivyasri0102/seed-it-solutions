/**
 * Problem: Q0.47 - Check Uppercase or Lowercase Letter
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, programming
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-17
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch=sc.next().charAt(0);
        if(ch >= 'A' && ch <= 'Z'){
            System.out.println("UPPERCASE");
        }
        else{
            System.out.println("LOWERCASE");
        }
       
            
       

    }
}
