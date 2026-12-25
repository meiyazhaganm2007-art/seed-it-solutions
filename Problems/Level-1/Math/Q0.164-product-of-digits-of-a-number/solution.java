/**
 * Problem: Q0.164 - Product of Digits of a Number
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
        long n = sc.nextInt();
      long product = 1;
      while(n>0){
        long digit = n%10;
        product = product * digit;
        n = n / 10;
      }
      System.out.println(product);
    }
}
