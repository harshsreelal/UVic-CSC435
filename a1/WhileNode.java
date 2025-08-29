class WhileNode extends ASTNode {
    private ASTNode condition;
    private ASTNode body;

    public WhileNode(ASTNode condition, ASTNode body) {
        super(0, 0, "while");
        this.condition = condition;
        this.body = body;
    }

    @Override
    public void print() {
        System.out.print("    while (");
        condition.print();
        System.out.println(")");
        body.print();
    }
}