/**
 * Problem: Q0.271 - Print Duplicate Characters in String
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-28
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine().toLowerCase();
      for(int i=0;i<str.length();i++){
        char ch = str.charAt(i);
        if(ch == ' ' || str.indexOf(ch)!=i){
          continue;
        }
        int count = 0;
        for(int j = 0; j < str.length(); j++){
          if(str.charAt(j) == ch){
            count++;
          }
        }
        if(count>1){
          System.out.print(ch+" ");
          
        }
      }
      
    }
}
