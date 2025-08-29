class IfNode extends ASTNode {
    private ASTNode condition;
    private ASTNode thenBlock;
    private ASTNode elseBlock;

    public IfNode(int line, int column, ASTNode condition, ASTNode thenBlock, ASTNode elseBlock) {
        super(line, column, "if");
        this.condition = condition;
        this.thenBlock = thenBlock;
        this.elseBlock = elseBlock;
    }

    public ASTNode getCondition() {
        return condition;
    }

    public ASTNode getThenBlock() {
        return thenBlock;
    }

    public ASTNode getElseBlock() {
        return elseBlock;
    }

    public void print() {
        System.out.print("    if (");
        condition.print();
        System.out.println(")");
        thenBlock.print();
        if (elseBlock != null) {
            System.out.println("    else");
            elseBlock.print();
        }
    }
}