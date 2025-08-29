class IfNode extends ASTNode {
    private ASTNode condition;
    private ASTNode thenBlock;
    private ASTNode elseBlock;

    public IfNode(ASTNode condition, ASTNode thenBlock, ASTNode elseBlock) {
        super(0, 0, "if");
        this.condition = condition;
        this.thenBlock = thenBlock;
        this.elseBlock = elseBlock;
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