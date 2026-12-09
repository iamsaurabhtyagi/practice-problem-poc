package com.saurabh.playground.valid_bracket;

import java.util.Map;
import java.util.Stack;

/**
 * Solution for valid bracket problem. Note solution expecting only bracket in input
 */
public class Solution {
    private static final Map<Character, Character> closingBracket = Map.of('}','{',']','[',')','(');
    public static void main(String[] args) {
        String str = "{[()]}";
        var isValid = checkValidParentheses(str);
        System.out.println(isValid);
    }

    private static boolean checkValidParentheses(String str) {
        Stack<Character> bracket = new Stack<>();
        for (char ch : str.toCharArray()) {
            if(closingBracket.containsKey(ch)) {
                if(bracket.empty())
                    return false;

                var item = bracket.pop();
                if(item != closingBracket.get(ch))
                    return false;
            } else {
                bracket.push(ch);
            }
        }
        return bracket.empty();
    }
}
