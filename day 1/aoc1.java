import java.util.List;

public class aoc1 {
    public static void main(String[] args) {
        instructionReader reader = new instructionReader("day 1/input1.txt");
        List<String> instructions = reader.readInstrunctions();
        PasswordEvaluator evaluator = new PasswordEvaluator(instructions);
        int pwd = evaluator.calculatePwd();
        System.out.println("The password is: " + pwd);
    }
}
