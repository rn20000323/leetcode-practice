package com.blind75.easy.Strings;

/*
Given two strings s and t, return true if t is an anagram of s, and false otherwise.
 */
public class ValidAnagram {

    public boolean isAnagram(String s, String t){
        if(s.length()!=t.length()) return false;
        int[] freq = new int[26];
        for(char c : s.toCharArray()){
                freq[c-'a']++;
        }
        for(char c : t.toCharArray()){
            freq[c-'a']--;
        }
        for(int i : freq){
            if(i!=0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        ValidAnagram validAnagram = new ValidAnagram();
        System.out.println(validAnagram.isAnagram("rat","car"));
    }

}
