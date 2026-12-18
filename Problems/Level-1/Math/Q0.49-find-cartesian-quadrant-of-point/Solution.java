/**
 * Problem: Q0.49 - Find Cartesian Quadrant of Point
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, programming
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-18
 * Language: java
 * Test Cases: 24 / 30 Passed (80%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        if(x==0 && y==0){
            System.out.println("Point lies at the origin");
        }
        else if(x>0 && y>0){
            System.out.println("Point lies in the First quandrant");
        }
        else if(x<0 && y>0){
            System.out.println("Point lies in the Second quandrant");
        }
        else if(x<0 && y<0){
            System.out.println("Point lies in the Third quandrant");
        }
        else if(x>0 && y<0){
            System.out.println("point lies in the Fourth quandrant");
        }
        
        // Write your solution here
    }
}
