package com.calculator.interpreter;

import java.util.Stack;

interface Expression {
    int interpret();
}

class NumberExpression implements Expression {
    private final int number;

    public NumberExpression(int number) {
        this.number = number;
    }

    @Override
    public int interpret() {
        return number;
    }
}

class AddExpression implements Expression {
    private final Expression left;
    private final Expression right;

    public AddExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret() {
        return left.interpret() + right.interpret();
    }
}

class SubtractExpression implements Expression {
    private final Expression left;
    private final Expression right;

    public SubtractExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret() {
        return left.interpret() - right.interpret();
    }
}

class ExpressionParser {
    public static Expression parse(String expression) {

        //kalin operators wate spaces add wenna.
        String spacedExpression = expression.replaceAll("(?<=\\d)(?=[-+])|(?<=[-+])(?=\\d)", " ");

        String[] tokens = spacedExpression.split(" ");
        Stack<Expression> stack = new Stack<>();

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];

            if (token.equals("+")) {
                Expression left = stack.pop();
                Expression right = new NumberExpression(Integer.parseInt(tokens[++i]));
                stack.push(new AddExpression(left, right));

            } else if (token.equals("-")) {
                Expression left = stack.pop();
                Expression right = new NumberExpression(Integer.parseInt(tokens[++i]));
                stack.push(new SubtractExpression(left, right));

            } else {
                stack.push(new NumberExpression(Integer.parseInt(token)));
            }
        }
        return stack.pop();
    }
}

public class CalculatorApp {
    public static void main(String[] args) {
        String input = "10-5+8+2";
        System.out.println("Evaluating expression: " + input);

        Expression expressionTree = ExpressionParser.parse(input);
        int result = expressionTree.interpret();

        System.out.println("Final Result: " + result);
    }
}