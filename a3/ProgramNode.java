import java.util.ArrayList;
import java.util.List;

public class ProgramNode extends ASTNode {
    private List<ASTNode> functions;

    public ProgramNode(int line, int column, String label) {
        super(line, column, label);
        this.functions = new ArrayList<>();
    }

    public void addFunction(ASTNode func) {
        functions.add(func);
    }

    public List<ASTNode> getFunctions() {
        return functions;
    }

    @Override
    public void print() {
        for (ASTNode func : functions) {
            func.print();
            System.out.println();
        }
    }
}
