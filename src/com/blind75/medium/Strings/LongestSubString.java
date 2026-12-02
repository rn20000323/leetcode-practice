package com.blind75.medium.Strings;

import java.util.HashSet;

/*
Given a string s, find the length of the longest substring without duplicate characters.
Input: s = "abcabcbb"
Output: 3
 */
public class LongestSubString {

    public int lengthOfLongestSubstring(String s) {
        if(s.length()<=1) return s.length();
        int i,j=0;
        int maxSubString=0;
        int currSubString=0;
        HashSet<Character> visited = new HashSet<>();
        while(j<s.length()){
            if(visited.contains(s.charAt(j))){
                i=j-1;
                visited=new HashSet<>();
                visited.add(s.charAt(j));
                while(s.charAt(i)!=s.charAt(j)){
                    visited.add(s.charAt(i));
                    i--;
                }
                i++;
                maxSubString=Math.max(currSubString,maxSubString);
                maxSubString= Math.max(maxSubString,j-i+1);
                currSubString=j-i+1;
            } else {
                visited.add(s.charAt(j));
                currSubString++;
            }
            j++;
        }
        return Math.max(maxSubString,currSubString);
    }

    // if(s.isEmpty()) return 0;
    // HashMap<Character, Integer> map = new HashMap<>();
    // int maxLen=0;
    // for(int i=0; i<s.length(); i++){
    //     int j=i;
    //     int currLen=0;
    //     while(j<s.length() && map.get(s.charAt(j))==null){
    //         map.put(s.charAt(j++),1);
    //         currLen++;
    //     }
    //     if(currLen==s.length()) return currLen;
    //     if(currLen>maxLen) maxLen=currLen;
    //     map = new HashMap<>();
    // }
    // return maxLen;

    public static void main(String[] args) {
        LongestSubString longestSubString = new LongestSubString();
        System.out.println(longestSubString.lengthOfLongestSubstring("ccbbcc"));
    }

}
