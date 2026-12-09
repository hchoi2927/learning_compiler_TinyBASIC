import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ParserRunner {
    public static void main(String[] args) throws Exception {
        String[] testProgram = 
            {
                "BASIC_test_programs/dog_years.bas",
                "BASIC_test_programs/in_conversion.bas",
                "BASIC_test_programs/math_operations.bas",
                "BASIC_test_programs/number_guess.bas",
                "BASIC_test_programs/timer.bas"
            };

        for(int i = 0; i < testProgram.length; i++)
        {
            System.out.println("---" + testProgram[i] + "---"); //header

            String test = Files.readString(Path.of(testProgram[i]));
            Lexer lexer = new Lexer(test);
            List<Token> tokens = lexer.scanTokens(); //scan to tokens
            Parser parser = new Parser(tokens);    //give tokens to the parser
             List<Statement> program = parser.parseProgram();   


            for (int x = 0; x < program.size(); x++) {
                System.out.println(program.get(x));

                System.out.println();
            }
            //print statements (each one)


        }

    }
}