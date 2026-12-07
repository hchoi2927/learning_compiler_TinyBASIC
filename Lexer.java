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
        while (!isAtEnd()) {
            start = current;
            scanToken();
        }
        tokens.add(new Token(TokenType.EOF, "", line));
        return tokens;
    }

    private void scanToken() {
        char c = advance();
        switch (c) {
            case '+': addToken(TokenType.PLUS); break;
            case '-': addToken(TokenType.MINUS); break;
            case '*': addToken(TokenType.STAR); break;
            case '/': addToken(TokenType.SLASH); break;
            case '<': addToken(TokenType.LESS); break;
            case '>': addToken(TokenType.GREATER); break;
            case '=': addToken(TokenType.EQUAL); break;
            case '(': addToken(TokenType.LEFT_PAREN); break;
            case ')': addToken(TokenType.RIGHT_PAREN); break;
            case ',': addToken(TokenType.COMMA); break;

            case ' ': case '\t': case '\r': break;   // skip spaces

            case '\n':
                addToken(TokenType.NEWLINE);
                line++;
                break;

            case '"': string(); break;

            default:
                if (Character.isDigit(c)) {
                    number();
                } else if (Character.isLetter(c)) {
                    word();
                } else {
                    throw new RuntimeException("Line " + line + ": unexpected character '" + c + "'");
                }
        }
    }

    // ---------- YOU WRITE THESE ----------

    private void number() {
        // TODO
    }

    private void string() {
        // TODO
    }

    private void word() {
        // TODO
    }

    // ---------- helpers ----------

    private char advance() {               // read a character and move forward
        return source.charAt(current++);
    }

    private char peek() {                  // look at the next character without moving
        return isAtEnd() ? '\0' : source.charAt(current);
    }

    private boolean isAtEnd() {
        return current >= source.length();
    }

    private void addToken(TokenType type) { // save the text from start to current
        tokens.add(new Token(type, source.substring(start, current), line));
    }
}
