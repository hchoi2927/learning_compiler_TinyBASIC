interface Expression {
    int evaluate();
}

class NumberExpression implements Expression {
    int value;

    NumberExpr(int value) {
        this.value = value;
    }

    public int evaluate() {
        return value;
    }
}

class BinaryExpression implements Expression {
    Expression left;
    char op;
    Expression right;

    BinaryExpression(Expression left, char op, Expression right) {
        this.left = left;
        this.op = op;
        this.right = right;
    }

    public int evaluate() {
        int a = left.evaluate();
        int b = right.evaluate();
        if (op == '+') return a + b;
        if (op == '-') return a - b;
        if (op == '*') return a * b;
        if (op == '/') return a / b;
        throw new RuntimeException("Unknown operator " + op);
    }
}

public class TreePractice {
    public static void main(String[] args) {
        // the tree for 2 + 3 * 4
        Expr tree = new BinaryExpr(
            new NumberExpr(2),
            '+',
            new BinaryExpr(new NumberExpr(3), '*', new NumberExpr(4))
        );

        System.out.println(tree.evaluate());
    }
}