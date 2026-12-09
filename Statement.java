import java.util.*;

public class Statement {
    int lineNum;
}

class LET_statement extends Statement {
    String name;
    Expression val;

    public LET_statement(int lineNum, String name, Expression val)
    {
            this.lineNum = lineNum;
            this.name = name;
            this.val = val; 
    }

    public String toString(){
            return lineNum + " LET " + name + " = " + val; 
    }
}

class PRINT_statement extends Statement {
    List<Expression> items;

    public PRINT_statement(List<Expression> i, int line)
    {
        items = i;
        this.lineNum = line;
    }

    public String toString() {
        String result = lineNum + " PRINT ";
        for (int i = 0; i < items.size(); i++) {
            if (i > 0)
            result += ", ";

            result += items.get(i);
        }

        return result;
    }
}

class INPUT_statement extends Statement {
    String name;

    public INPUT_statement(String name, int line) {
        this.name = name;
        this.lineNum = line;
    }

    public String toString() {
        return lineNum + " INPUT " + name;
    }
}

class IF_statement extends Statement {
    Expression left;
    char op;
    Expression right;
    int jump;

    public IF_statement(Expression l, char operation, Expression r, int jumpTo, int line) {
        left = l;
        op = operation;
        right = r;
        jump = jumpTo;
        this.lineNum = line;
    }

    public String toString() {
        return lineNum + " IF " + left + " " + op + " " + right + " THEN GOTO " + jump;
    }
}

class GoTo_statement extends Statement{
int jump; 
    public GoTo_statement(int line, int num){
        this.lineNum = line;
        this.jump = num; 
    }

    public String toString() {
        return lineNum + " GOTO " + jump;
    }
}

class END_statement extends Statement{  

    END_statement(int line) {
        this.lineNum = line;
    }

    public String toString() {
        return lineNum + " END";
    }
}
