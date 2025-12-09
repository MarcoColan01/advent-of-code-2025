import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class instructionReader{
    private final String filename;

    public instructionReader(String filename){
        System.out.println(filename);
        this.filename = filename;
    }
    public List<String> readInstrunctions() {
        List<String> instrunctions = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(filename))){
            String line = reader.readLine();
            while(line != null){
                instrunctions.add(line);
                line = reader.readLine();
                
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return instrunctions;
    }
}