import java.util.*;

public class VM {
    Stack<Integer> stack = new Stack<>();   // the pile of numbers

    void push(int n) {
        stack.push(n);
    }

    int pop() {
        return stack.pop();
    }

    public void run(List<Step> code) {
        Map<String, Integer> vars = new HashMap<>();   // variable name → value
        Scanner input = new Scanner(System.in);
        int pc = 0;                                     // which step we're on

        while (true) {
            Step ins = code.get(pc);
            pc++;
            String op = ins.direction;

            if (op.equals("PUSH"))
                push(ins.num);
            else if (op.equals("LOAD"))
                push(vars.getOrDefault(ins.label, 0));
            else if (op.equals("STORE"))
                vars.put(ins.label, pop());

            else if (op.equals("ADD")) {
                int b = pop();
                int a = pop();
                push(a + b);
            }
            else if (op.equals("SUB")) {
                int b = pop();
                int a = pop();
                push(a - b);
            }
            else if (op.equals("MUL")) {
                int b = pop();
                int a = pop();
                push(a * b);
            }
            else if (op.equals("DIV")) {
                int b = pop();
                int a = pop();
                push(a / b);
            }

            else if (op.equals("LT")) {
                int b = pop();
                int a = pop();
                if (a < b) push(1); else push(0);
            }
            else if (op.equals("GT")) {
                int b = pop();
                int a = pop();
                if (a > b) push(1); else push(0);
            }
            else if (op.equals("EQ")) {
                int b = pop();
                int a = pop();
                if (a == b) push(1); else push(0);
            }

            else if (op.equals("JUMP"))
                pc = ins.num;
            else if (op.equals("JUMP_IF_TRUE")) {
                if (pop() == 1)
                    pc = ins.num;
            }

            else if (op.equals("PRINT_NUM"))
                System.out.print(pop());
            else if (op.equals("PRINT_STR"))
                System.out.print(ins.label);
            else if (op.equals("PRINT_NEWLINE"))
                System.out.println();

            else if (op.equals("INPUT")) {
                System.out.print("? ");
                vars.put(ins.label, input.nextInt());
            }

            else if (op.equals("HALT"))
                return;

            else
                throw new RuntimeException("Unknown instruction " + op);
        }
    }
}