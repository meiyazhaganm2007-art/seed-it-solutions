/**
 * Problem: Q0.93 - Reverse Lowercase Alphabet Triangle Pattern
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
      for(int i = 1; i<=n; i++){
        for(int j = i; j>=1; j--){
          System.out.print((char)('a' + j - 1));
        }
        System.out.println();
      }
      
    }
}
