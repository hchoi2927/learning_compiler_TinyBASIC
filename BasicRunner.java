import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;

public class BasicRunner {
   public static void main(String[] args) throws Exception {
        String file = "BASIC_test_programs/number_guess.bas";   // change this to run a different program

        String source = Files.readString(Path.of(file));
        List<Token> tokens = new Lexer(source).scanTokens();
        List<Statement> program = new Parser(tokens).parseProgram();
        List<Step> code = new Compiler().compile(program);

        System.out.println("-COMPILED INSTRUCTIONS-");
        for (int i = 0; i < code.size(); i++)
        {
            System.out.println(i + ": " + code.get(i));
        }

        System.out.println();
        System.out.println("-RUNNING-");
        new VM().run(code);
    }
}
