package com.saurabh.playground.valid_bracket;

import java.util.Map;
import java.util.Stack;

/**
 * Solution for valid bracket problem. Solution expecting to handle integer, other symbols as well
 */
public class ValidBracketSolution {
    private static final Map<Character, Character> openBrackets = Map.of('{','}','[',']','(',')');
    private static final Map<Character, Character> closingBracket = Map.of('}','{',']','[',')','(');
    public static void main(String[] args) {
        var str = "{5+[10+20*(a+b)/a/b] x+y }";
        var valid = validBracket(str);
        System.out.println(valid);
    }

    private static boolean validBracket(String str) {
        var stack = new Stack<Character>();
        for(char ch : str.toCharArray()) {
            if(openBrackets.containsKey(ch) || closingBracket.containsKey(ch)) {
                if(closingBracket.containsKey(ch)) {
                    if(stack.empty())
                        return false;

                    var item = stack.pop();
                    if(item != closingBracket.get(ch))
                        return false;
                } else {
                    stack.push(ch);
                }
            }
        }
        return stack.empty();
    }
}
