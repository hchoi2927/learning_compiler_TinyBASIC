interface Expression {
    int evaluate();
}

class NumberExpression implements Expression {
    int value;

    NumberExpression(int value) {
        this.value = value;
    }

    public int evaluate() {
        return value;
    }
}

class BinaryExpression implements Expression {
    Expression left;
    char c;
    Expression right;

    BinaryExpression(Expression left, char c, Expression right) {
        this.left = left;
        this.c = c;
        this.right = right;
    }

    public int evaluate() {
        int a = left.evaluate();
        int b = right.evaluate();
        if (c == '+') return a + b;
        if (c == '-') return a - b;
        if (c == '*') return a * b;
        if (c == '/') return a / b;
        throw new RuntimeException("Unknown operator " + c);
    }
}

public class TreePractice {
    public static void main(String[] args) {
        // the tree for 2 + 3 * 4
        Expression tree = new BinaryExpression(
            new NumberExpression(2),
            '+',
            new BinaryExpression(new NumberExpression(3), '*', new NumberExpression(4))
        );

        Expression a = new BinaryExpression(
        new BinaryExpression( new NumberExpression(2), '+', new NumberExpression(3)),
        '*',
        new NumberExpression(4)
        );

        System.out.println(tree.evaluate());
        System.out.println(a.evaluate());
    }
}