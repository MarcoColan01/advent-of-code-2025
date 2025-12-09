import java.util.ArrayList;
import java.util.List;

public class PasswordEvaluator {
    private final List<String> rotations;

    public PasswordEvaluator(List<String> rotations){
        this.rotations = new ArrayList<>(rotations);
    }

    public int calculatePwd(){
        int pwd = 0;
        int dial = 50;
        
        for(String rotation: rotations){
            String[] parts = rotation.split("(?<=\\D)(?=\\d)");
            int number = Integer.parseInt(parts[1]);
            boolean isLeft = parts[0].equals("L");
            int delta = isLeft ? -number : number;
            dial = Math.floorMod(dial+delta, 100);
            if (dial == 0)
                pwd++;
        }
        return pwd;
    }
}
