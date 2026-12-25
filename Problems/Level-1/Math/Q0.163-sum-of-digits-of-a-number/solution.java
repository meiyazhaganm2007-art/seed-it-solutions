/**
 * Problem: Q0.163 - Sum of Digits of a Number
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
      int sum = 0;
      while(n>0){ 
        int digit = n % 10;
        sum = sum + digit;
        n = n / 10;
      }
      System.out.println(sum);
    }
}
