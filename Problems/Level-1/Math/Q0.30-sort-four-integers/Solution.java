/**
 * Problem: Q0.30 - Sort Four Integers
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
        int []n=new int[4];
        n[0]=sc.nextInt();        
        n[1]=sc.nextInt();
        n[2]=sc.nextInt();
        n[3]=sc.nextInt();
        Arrays.sort(n);
        System.out.println(n[0]+" "+n[1]+" "+n[2]+" "+n[3]);
        // Write your solution here
    }
}
