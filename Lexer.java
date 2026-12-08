import java.util.*;

public class Lexer {
    private final String source;
    private final List<Token> tokens = new ArrayList<>();
    private int start = 0;     // where the current token began
    private int current = 0;   // character we're about to read
    private int line = 1;

    private static final Map<String, TokenType> KEYWORDS = Map.of(
        "PRINT", TokenType.PRINT,
        "LET",   TokenType.LET,
        "INPUT", TokenType.INPUT,
        "IF",    TokenType.IF,
        "THEN",  TokenType.THEN,
        "GOTO",  TokenType.GOTO,
        "END",   TokenType.END
    );

    public Lexer(String source) {
        this.source = source;
    }

    public List<Token> scanTokens() {
        while (!AtEnd()) {
            start = current;
            scanOne();
        }
        tokens.add(new Token(TokenType.EOF, "", line)); //when nothing left to read in the file. Read as End Of File on current line. 
        return tokens;
    }

   private void scanOne() {
    char c = next();

    //basic operations
    if (c == '+') 
        addToken(TokenType.PLUS);
    else if (c == '-') 
        addToken(TokenType.MINUS);
    else if (c == '*') 
        addToken(TokenType.MULTIPLY);
    else if (c == '/') 
        addToken(TokenType.DIVIDE);

    //comparing, binary, comma, parenthesis
    else if (c == '<') 
        addToken(TokenType.LESS);
    else if (c == '>') 
        addToken(TokenType.GREATER);
    else if (c == '=') 
        addToken(TokenType.EQUAL);
    else if (c == '(') 
        addToken(TokenType.LEFT_P);
    else if (c == ')') 
        addToken(TokenType.RIGHT_P);
    else if (c == ',') 
        addToken(TokenType.COMMA);

    //structural, spacing, skip**
    else if (c == ' ' || c == '\t' || c == '\r') 
        return;   // spaces: skip, structure & spacing

    else if (c == '\n') { //new line
        addToken(TokenType.NEWLINE);
        line++;
    }

    // identifies types for each character read
    else if (c == '"') 
        string();
    else if (Character.isDigit(c)) 
        number();
    else if (Character.isLetter(c)) 
        word();

    //handles unexpected character: where and what?
    else throw new RuntimeException("Line " + line + ": unexpected character '" + c + "'");
}

    private void number() {
        while (Character.isDigit(peek()))
            next();

        addToken(TokenType.NUMBER);
    }

    private void string() {
        while (peek() != '"' && peek() != '\n' && !AtEnd()) //must be able to include spaces in string**
            next();

        if (peek() != '"') 
        throw new RuntimeException("Line " + line + ": missing closing quotation"); //error catch

        next(); //reads closing quote

        addToken(TokenType.STRING);
    }
    //Note: remember to take off quotations later!!!

    //read token, then check with KEYWORDS
    private void word() {
        while (Character.isLetter(peek()))
            next();

        String text = source.substring(start, current);

        if(KEYWORDS.containsKey(text))
            addToken(KEYWORDS.get(text)); 

        else if (text.length() == 1)
            addToken(TokenType.VAR);

        else
            throw new RuntimeException("Line " + line + ": unknown word '" + text + "'");
    }


    private char next() {               //move forward
        return source.charAt(current++);
    }

    private char peek() {           //examine next char      
       if(AtEnd())
        return '\0'; //nothing here char
       else
        return source.charAt(current);
    }

    private boolean AtEnd() { //whether or not current pointer has reached end of text
        return current >= source.length();
    }

    private void addToken(TokenType type) { // save the text from start to current, creating & saving new token
        tokens.add(new Token(type, source.substring(start, current), line));
    }
}
