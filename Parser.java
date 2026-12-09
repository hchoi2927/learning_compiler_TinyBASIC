import java.util.*;

public class Parser {
    private final List<Token> tokens;   
    private int current = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    //empty list of statements, reads in
    List<Statement> parseProgram() {
        List<Statement> program = new ArrayList<>();
        while (!atEnd()) {
            if (currentCheck(TokenType.NEWLINE)) 
                continue;
            program.add(statement());
        }
        return program;
    }

    Expression factor(){
        if(currentCheck(TokenType.NUMBER))
            return new NumberExpression(Integer.parseInt(previous().text));

        if (currentCheck(TokenType.VAR))
        return new VariableExpression(previous().text);

        throw new RuntimeException("Line " + peek().line + ": num or var expected");
    }

    Expression term() {
    Expression left = factor();

        while (currentCheck(TokenType.MULTIPLY) || currentCheck(TokenType.DIVIDE)) {
            char operator = previous().text.charAt(0);
            Expression right = factor();

            left = new BinaryExpression(left, operator, right);
        }

        return left;
    }

    Expression expression () {
        Expression left = term();

        while (currentCheck(TokenType.PLUS) || currentCheck(TokenType.MINUS))
        {
            char op = previous().text.charAt(0);
            Expression right = term();
            left = new BinaryExpression(left, op, right);
        }

        return left;
    }


    private Token peek(){
        return tokens.get(current);
    }
    
    private Token previous() {
        return tokens.get(current - 1);
    }

    private boolean atEnd() {
        return peek().type == TokenType.EOF;
    }

    private Token next(){
        if(atEnd() == false)
         current++; 

        return previous();
    }

    private boolean check(TokenType type) {
        return peek().type == type;
    }

        private boolean currentCheck(TokenType type) {
        if (check(type)) {
            next();
            return true;
        }
        return false;
    }

    private Token expect(TokenType type, String message){
        if (check(type))
            return next();

        else
        throw new RuntimeException("Line " + peek().line + ": " + message);
    }


    Statement statement() {
        Token lineToken = expect(TokenType.NUMBER, "every line must start with a line number");
        int lineNum = Integer.parseInt(lineToken.text);

        Statement s;

        if (currentCheck(TokenType.LET))
            s = letStatement(lineNum);
        else if (currentCheck(TokenType.PRINT))
            s = printStatement(lineNum);
        else if (currentCheck(TokenType.INPUT))
            s = inputStatement(lineNum);
        else if (currentCheck(TokenType.IF))
            s = ifStatement(lineNum);
        else if (currentCheck(TokenType.GOTO))
            s = gotoStatement(lineNum);
        else if (currentCheck(TokenType.END))
            s = new END_statement(lineNum);
        else
            throw new RuntimeException("Line " + lineNum + ": unknown command");

        if (!atEnd())
            expect(TokenType.NEWLINE, "expected end of line");

        return s;
    }

    //LET 
    Statement letStatement(int lineNum) {
        Token name = expect(TokenType.VAR, "expected a var after LET");
        expect(TokenType.EQUAL, "expected = after the var");
        Expression val = expression();
        return new LET_statement(lineNum, name.text, val);
    }

    //PRINt
    Statement printStatement(int lineNum) {
        List<Expression> items = new ArrayList<>();
        items.add(printItem());
        while (currentCheck(TokenType.COMMA))
            items.add(printItem());
        return new PRINT_statement(items, lineNum);
    }

    Expression printItem() {
        if (currentCheck(TokenType.STRING)) {
            String text = previous().text;
            return new StringExpression(text.substring(1, text.length() - 1));   // remove the quotes
        }
        return expression();
    }

    Statement inputStatement(int lineNum) {
        Token name = expect(TokenType.VAR, "expected a variable after INPUT");
        return new INPUT_statement(name.text, lineNum);
    }

    Statement ifStatement(int lineNum) {
        Expression left = expression();

        char op;
        if (currentCheck(TokenType.LESS) || currentCheck(TokenType.GREATER) || currentCheck(TokenType.EQUAL))
            op = previous().text.charAt(0);
        else
            throw new RuntimeException("Line " + lineNum + ": expected <, >, or =");

        Expression right = expression();
        expect(TokenType.THEN, "expected THEN");
        expect(TokenType.GOTO, "expected GOTO after THEN");
        Token target = expect(TokenType.NUMBER, "expected a line number after GOTO");
        return new IF_statement(left, op, right, Integer.parseInt(target.text), lineNum);
    }

    // GOTO 20
    Statement gotoStatement(int lineNum) {
        Token target = expect(TokenType.NUMBER, "expected a line number after GOTO");
        return new GoTo_statement(lineNum, Integer.parseInt(target.text));
    }

}
