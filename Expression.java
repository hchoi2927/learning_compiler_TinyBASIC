public interface Expression {
}

class NumberExpression implements Expression { //number node
    int value;

    NumberExpression(int value) {
        this.value = value;
    }

    public String toString() {
        return "" + value;
    }
}

class VariableExpression implements Expression { //store variable
    String name;

    VariableExpression(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}

class BinaryExpression implements Expression { // holds right and left side with operator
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

class StringExpression implements Expression {
    String txt;

    StringExpression(String text) {
        this.txt = text;
    }

    public String toString() {
        return "\"" + txt + "\"";
    }
}