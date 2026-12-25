/**
 * Problem: Q0.166 - Reverse Digits of a Number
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
        String n = sc.next();
      String rev = "";
      for(int i = n.length()-1;i>=0;i--){
        rev = rev + n.charAt(i);
      }
      System.out.println(rev);
    }
}
