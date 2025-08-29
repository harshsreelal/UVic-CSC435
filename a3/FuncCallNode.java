import java.util.List;

class FuncCallNode extends ASTNode {
    private String name;
    private List<ASTNode> args;

    public FuncCallNode(int line, int column, String name, List<ASTNode> args) {
        super(line, column, "funccall");
        this.name = name;
        this.args = args;
    }

    public String getName() {
        return name;
    }

    public List<ASTNode> getArgs() {
        return args;
    }

    @Override
    public void print() {
        System.out.print(name + "(");
        for (int i = 0; i < args.size(); i++) {
            args.get(i).print();
            if (i < args.size() - 1) System.out.print(", ");
        }
        System.out.print(")");
    }
}