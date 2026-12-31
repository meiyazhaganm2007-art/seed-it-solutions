/**
 * Problem: Q0.227 - Reverse Second Half of Array
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-31
 * Language: java
 */

import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
      for(int i = 0; i < n; i++)
        a[i] = sc.nextInt();
      for(int i = n/2, j = n-1; i < j; i++, j--)
        {
          int t = a[i];
          a[i] = a[j];
          a[j] = t;
        }
      for(int i = 0; i < n; i++)
        System.out.print(a[i] + " ");
    }
}
