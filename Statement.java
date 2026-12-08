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

class INPUT_statement extends Statement{
     String name;

     public INPUT_statement (String name){
        this.name = name; 
     }

     public String toString(){
        return "INPUT " + "name"; 
     }
}

class IF_statement extends Statement{
    Expression left;
    char op;
    Expression right;
    int line;

    public IF_statement (Expression l, char operation, Expression r, int lineNum)
    {
        left = l;
        op = operation;
        right = r;
        line = lineNum;
    }

    public String toString ()
    {
        return "IF" + left + op + right + "THEN" + line;
    }
}

class GoTo_statement extends Statement{
    int lineNum;

    public GoTo_statement(int line){
        lineNum = line;
    }
}

class END_statement extends Statement{
    int lineNum;
    
    END_statement(int line) {
        this.lineNum = line;
    }
}
