/**
 * Problem: Q0.59 - Check Power of Two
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
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("NO");
        }
        else {
            while (n%2==0){
                n=n/2;
            }
            if(n==1){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
       
        
        // Write your solution here
    }
}
