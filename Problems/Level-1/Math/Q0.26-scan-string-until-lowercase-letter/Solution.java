/**
 * Problem: Q0.26 - Scan String Until Lowercase Letter
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, programming
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-18
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if(sc.hasNextLine()){
            String s=sc.nextLine();
            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);
                if(Character.isLowerCase(ch)){
                    break;
                }
                System.out.print(ch);
            }
        }
        // Write your solution here
    }
}
