class WhileNode extends ASTNode {
    private ASTNode condition;
    private ASTNode body;

    public WhileNode(int line, int column, ASTNode condition, ASTNode body) {
        super(line, column, "while");
        this.condition = condition;
        this.body = body;
    }

    public ASTNode getCondition() {
        return condition;
    }

    public ASTNode getBody() {
        return body;
    }

    @Override
    public void print() {
        System.out.print("    while (");
        condition.print();
        System.out.println(")");
        body.print();
    }
}