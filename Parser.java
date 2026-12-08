import java.util.List;

public class Parser {
    private final List<Token> tokens;   
    private int current = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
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

}
