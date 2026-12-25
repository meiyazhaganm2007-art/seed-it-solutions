/**
 * Problem: Q0.165 - Print Digits in Reverse Order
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
      for(int i = n.length()-1;i>=0;i--){
        System.out.print(n.charAt(i));
        if(i!=0){
          System.out.print(" ");
        }
        
      }
    }
}
