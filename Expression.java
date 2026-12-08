public interface Expression {
}

class NumberExpression implements Expression {
    int value;

    NumberExpression(int value) {
        this.value = value;
    }

    public String toString() {
        return "" + value;
    }
}

class VariableExpression implements Expression {
    String name;

    VariableExpression(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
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

    public String toString() {
        return "(" + left + " " + op + " " + right + ")";
    }
}