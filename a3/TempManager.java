import java.util.*;

public class TempManager {
    private int tempCount = 0;
    private int labelCount = 0;
    private final Map<String, String> tempMap = new LinkedHashMap<>();
    private final List<String> irBuffer = new ArrayList<>();
    
    public String newTemp(String typeLetter) {
        String temp = "T" + tempCount++;
        tempMap.put(temp, typeLetter);
        return temp;
    }

    public String newLabel(String base) {
        return base.toUpperCase() + labelCount++;
    }

    public void emitAll() {
        for (Map.Entry<String, String> entry : tempMap.entrySet()) {
            System.out.println("    TEMP " + entry.getKey().substring(1) + ":" + entry.getValue() + ";");
        }
        for (String line : irBuffer) {
            System.out.println(line);
        }
    }


    public void addIR(String line) {
        irBuffer.add(line);
    }   

    public void reset() {
        tempCount = 0;
        labelCount = 0;
        tempMap.clear();
        irBuffer.clear();
    }
}
