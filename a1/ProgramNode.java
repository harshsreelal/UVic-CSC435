class ProgramNode extends ASTNode {
    public ProgramNode(int line, int column, String label) {
        super(line, column, label);
    }

    public void addFunction(ASTNode func) {
        addChild(func);
    }

    public void print() {
        for (ASTNode child : children) {
            child.print();
            System.out.println();
        }
    }
}