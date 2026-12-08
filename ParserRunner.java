import java.util.List;

public class ParserRunner {
    public static void main(String[] args) {
        String math = "2 + 3 * 4";

        List<Token> tokens = new Lexer(math).scanTokens();
        Parser parser = new Parser(tokens);

        System.out.println(parser.expression());
    }
}