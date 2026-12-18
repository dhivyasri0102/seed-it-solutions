/**
 * Problem: Q0.73 - Solid Rectangle Star Pattern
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
        int x=sc.nextInt();
        int y=sc.nextInt();
        for(int i=1;i<=x;i++){
            for(int j=1;j<=y;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        
        // Write your solution here
    }
}
