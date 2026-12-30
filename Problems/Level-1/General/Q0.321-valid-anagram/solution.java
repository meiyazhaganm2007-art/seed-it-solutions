/**
 * Problem: Q0.321 - Valid Anagram
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next(),t = sc.next();
        int a[] = new int[256];
      if(s.length()!=t.length())
        System.out.println("false");
      else
      {
        for(int i = 0; i < s.length(); i++)
          {
            a[s.charAt(i)]++;
            a[t.charAt(i)]--;
          }
        boolean f = true;
        for(int i = 0; i < 256; i++)
          if(a[i]!=0)f=false;
        System.out.println(f);
      }
      
    }
}
