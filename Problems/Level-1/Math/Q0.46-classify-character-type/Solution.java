/**
 * Problem: Q0.46 - Classify Character Type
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
        char ch=sc.next().charAt(0);
        if ((ch>='a' && ch<='z')||(ch>='A'&& ch<='Z')){
            System.out.println("ALPHABET");
        }
        else if(ch>='0' && ch<='9'){
            System.out.println("NUMBER");
        }
        else{
            System.out.println("SPECIAL CHARACTER");
        }
        
        // Write your solution here
    }
}
