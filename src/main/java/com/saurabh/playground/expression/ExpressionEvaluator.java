package com.saurabh.playground.expression;

import java.util.List;
import java.util.Stack;

public class ExpressionEvaluator {
    private static final List<Character> symbols = List.of('+', '-', '*', '/', '%');

    public static void main(String[] args) {
        var expression = "9167-++";
        var result = evaluateExpression(expression);
        System.out.println(result);
    }

    private static int evaluateExpression(String expression) {

        var result = 0;
        var stack = new Stack<Integer>();

        if(expression.isEmpty())
            return -1;

        for(char ch : expression.toCharArray()) {
            if(symbols.contains(ch) && stack.size() < 2)
                return -1;

            switch (ch) {
                case '+':
                    result = stack.pop() + stack.pop();
                    stack.push(result);
                    break;
                case '-':
                    result = stack.pop() - stack.pop();
                    stack.push(result);
                    break;
                case '*':
                    result = stack.pop() * stack.pop();
                    stack.push(result);
                    break;
                case '/':
                    result = stack.pop() / stack.pop();
                    stack.push(result);
                    break;
                case '%':
                    result = stack.pop() % stack.pop();
                    stack.push(result);
                    break;
                default:
                    stack.push(Integer.valueOf(String.valueOf(ch)));
            }
        }
        result = stack.pop();

        return stack.empty() ? result : -1;
    }
}
