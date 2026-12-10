import java.util.*;

public class Compiler {
    List<Step> code = new ArrayList<>();
    Map<Integer, Integer> lineStarts = new HashMap<>();   // BASIC line → instruction number

    public List<Step> compile(List<Statement> program) {
        for (int i = 0; i < program.size(); i++) {
            Statement s = program.get(i);
            lineStarts.put(s.lineNum, code.size());   // remember where this line starts
            compileStatement(s);
        }
        code.add(new Step("HALT"));

        // fix jumps: BASIC line numbers → instruction numbers
        for (int i = 0; i < code.size(); i++) {
            Step ins = code.get(i);
            if (ins.direction.equals("JUMP") || ins.direction.equals("JUMP_IF_TRUE")) {
                if (!lineStarts.containsKey(ins.num))
                    throw new RuntimeException("GOTO " + ins.num + ": that line doesn't exist");
                ins.num = lineStarts.get(ins.num);
            }
        }
        return code;
    }

    void compileStatement(Statement s) {
        if (s instanceof LET_statement) {
            LET_statement let = (LET_statement) s;
            compileExpression(let.val);
            code.add(new Step("STORE", let.name));
        }
        else if (s instanceof PRINT_statement) {
            PRINT_statement p = (PRINT_statement) s;
            for (int i = 0; i < p.items.size(); i++) {
                Expression item = p.items.get(i);
                if (i > 0)
                    code.add(new Step("PRINT_STR", " "));
                if (item instanceof StringExpression)
                    code.add(new Step("PRINT_STR", ((StringExpression) item).txt));
                else {
                    compileExpression(item);
                    code.add(new Step("PRINT_NUM"));
                }
            }
            code.add(new Step("PRINT_NEWLINE"));
        }
        else if (s instanceof INPUT_statement) {
            INPUT_statement in = (INPUT_statement) s;
            code.add(new Step("INPUT", in.name));
        }
        else if (s instanceof IF_statement) {
            IF_statement ifs = (IF_statement) s;
            compileExpression(ifs.left);
            compileExpression(ifs.right);
            if (ifs.op == '<')
                code.add(new Step("LT"));
            else if (ifs.op == '>')
                code.add(new Step("GT"));
            else
                code.add(new Step("EQ"));
            code.add(new Step("JUMP_IF_TRUE", ifs.jump));
        }
        else if (s instanceof GoTo_statement) {
            GoTo_statement g = (GoTo_statement) s;
            code.add(new Step("JUMP", g.jump));
        }
        else if (s instanceof END_statement) {
            code.add(new Step("HALT"));
        }
    }

    void compileExpression(Expression e) {
        if (e instanceof NumberExpression)
            code.add(new Step("PUSH", ((NumberExpression) e).value));
        else if (e instanceof VariableExpression)
            code.add(new Step("LOAD", ((VariableExpression) e).name));
        else if (e instanceof BinaryExpression) {
            BinaryExpression b = (BinaryExpression) e;
            compileExpression(b.left);
            compileExpression(b.right);
            if (b.op == '+')
                code.add(new Step("ADD"));
            else if (b.op == '-')
                code.add(new Step("SUB"));
            else if (b.op == '*')
                code.add(new Step("MUL"));
            else
                code.add(new Step("DIV"));
        }
    }
}