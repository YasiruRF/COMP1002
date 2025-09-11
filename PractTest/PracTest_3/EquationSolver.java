public class EquationSolver {

    public double solve(String equation) {
        DSAQueue postfixQueue = parseInfixToPostfix(equation);
        return evaluatePostfix(postfixQueue);
    }

    // Convert infix equation to postfix using Shunting Yard algorithm
    private DSAQueue parseInfixToPostfix(String equation) {
        DSAStack operatorStack = new DSAStack(50);
        DSAQueue postfixQueue = new CircularQueue(100);

        String[] tokens = equation.split(" ");

        for (String token : tokens) {
            if (token.length() == 0) {
                continue;
            }

            if (isNumber(token)) {
                try {
                    Double number = Double.valueOf(token);
                    postfixQueue.enqueue(number);
                } catch (NumberFormatException e) {
                    throw new RuntimeException("Invalid number: " + token);
                }
            } else if (isOperator(token)) {
                char operator = token.charAt(0);
                // Pop operators with higher or equal precedence
                while (!operatorStack.isEmpty() &&
                        !operatorStack.top().equals('(') &&
                        precedenceOf((Character) operatorStack.top()) >= precedenceOf(operator)) {
                    postfixQueue.enqueue(operatorStack.pop());
                }
                operatorStack.push(operator);
            } else if (token.equals("(")) {
                operatorStack.push('(');
            } else if (token.equals(")")) {
                // Pop until '(' is found
                while (!operatorStack.isEmpty() &&
                        !operatorStack.top().equals('(')) {
                    postfixQueue.enqueue(operatorStack.pop());
                }
                if (!operatorStack.isEmpty()) {
                    operatorStack.pop();
                } else {
                    throw new RuntimeException("Mismatched parentheses - missing opening parenthesis");
                }
            } else {
                throw new RuntimeException("Invalid token: " + token);
            }
        }

        while (!operatorStack.isEmpty()) {
            Object op = operatorStack.pop();
            if (op.equals('(') || op.equals(')')) {
                throw new RuntimeException("Mismatched parentheses - missing closing parenthesis");
            }
            postfixQueue.enqueue(op);
        }

        return postfixQueue;
    }

    private boolean isNumber(String token) {
        try {
            Double.parseDouble(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isOperator(String token) {
        return token.length() == 1 && "+-*/".contains(token);
    }

    // Evaluate postfix expression
    private double evaluatePostfix(DSAQueue postfixQueue) {
        DSAStack operandStack = new DSAStack(50);

        DSAQueue tempQueue = new CircularQueue(100);
        while (!postfixQueue.isEmpty()) {
            Object token = postfixQueue.dequeue();
            tempQueue.enqueue(token);
        }

        while (!tempQueue.isEmpty()) {
            Object token = tempQueue.dequeue();

            if (token instanceof Character) {
                // It's an operator
                if (operandStack.getCount() < 2) {
                    throw new RuntimeException("Invalid expression - not enough operands for operator: " + token);
                }

                double operand2 = (Double) operandStack.pop();
                double operand1 = (Double) operandStack.pop(); //

                double result = executeOperation((Character) token, operand1, operand2);
                operandStack.push(result);
            } else if (token instanceof Double) {
                // It's an operand
                operandStack.push(token);
            } else {
                throw new RuntimeException("Invalid token type in postfix queue: " + token.getClass().getSimpleName());
            }
        }

        if (operandStack.getCount() != 1) {
            throw new RuntimeException(
                    "Invalid expression - final stack should contain exactly one result, but contains: "
                            + operandStack.getCount() + " elements");
        }

        return (Double) operandStack.pop();
    }

    // Execute binary operation
    private double executeOperation(char op, double op1, double op2) {
        switch (op) {
            case '+':
                return op1 + op2;
            case '-':
                return op1 - op2;
            case '*':
                return op1 * op2;
            case '/':
                if (op2 == 0) {
                    throw new RuntimeException("Division by zero");
                }
                return op1 / op2;
            default:
                throw new RuntimeException("Unknown operator: " + op);
        }
    }

    // Get precedence of operator
    private int precedenceOf(char theOp) {
        switch (theOp) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            default:
                return 0;
        }
    }

    public void displayPostfix(String equation) {
        try {
            DSAQueue postfixQueue = parseInfixToPostfix(equation);
            System.out.print("Postfix: ");

            CircularQueue tempQueue = new CircularQueue(100);
            while (!postfixQueue.isEmpty()) {
                Object token = postfixQueue.dequeue();
                System.out.print(token + " ");
                tempQueue.enqueue(token);
            }
            System.out.println();
        } catch (RuntimeException e) {
            System.out.println("Error converting to postfix: " + e.getMessage());
        }
    }
}