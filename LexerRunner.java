import java.util.List;

public class LexerRunner {
    public static void main(String[] args) {
        String testProgram = "10 LET C = 10\n20 PRINT C\n";

        Lexer lexer = new Lexer(testProgram);
        List<Token> tokens = lexer.scanTokens();

        for (int i = 0; i < tokens.size(); i++) {
            System.out.println(tokens.get(i));
        }
    }
}