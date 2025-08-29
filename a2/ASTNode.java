import java.util.ArrayList;
import java.util.List;

abstract class ASTNode {
    protected int line;
    protected int column;
    protected String label;
    protected List<ASTNode> children = new ArrayList<>();
    protected ASTNode[] n;

    public ASTNode(int line, int column, String label) {
        this.line = line;
        this.column = column;
        this.label = label; 
        n = new ASTNode[5];
        for (int i = 0; i < 5; i++) {
            n[i] = null;
        }
    }

    public void addChild(ASTNode child) {
        if (child != null) children.add(child);
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }

    public String getType(SymbolTable table) {
        return "unknown";
    }

    public void print() {
        System.out.println("Some node:");
    }
}


