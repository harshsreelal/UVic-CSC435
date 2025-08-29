class BinaryExprNode extends ASTNode {
    private ASTNode left, right;
    private String operator;

    public BinaryExprNode(ASTNode left, String op, ASTNode right) {
        super(0, 0, "binexpr");
        this.left = left;
        this.operator = op;
        this.right = right;
    }

    @Override
    public void print() {
        left.print();
        System.out.print(operator);
        right.print();
    }
}