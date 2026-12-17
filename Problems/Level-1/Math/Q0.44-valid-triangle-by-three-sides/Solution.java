/**
 * Problem: Q0.44 - Valid Triangle by Three Sides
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
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if ((a+b>c)&&(b+c>a)&&(c+a>b)){
            System.out.println("Valid");
        }
        else{
            System.out.println("Not Valid");
        }
       
        
        // Write your solution here
    }
}
