import java.util.ArrayList;
import java.util.List;

abstract class ASTNode {
    protected int line;
    protected int column;
    protected String label;
    protected List<ASTNode> children = new ArrayList<>();

    public ASTNode(int line, int column, String label) {
        this.line = line;
        this.column = column;
        this.label = label;
    }

    public void addChild(ASTNode child) {
        if (child != null) children.add(child);
    }

    public abstract void print();
}


