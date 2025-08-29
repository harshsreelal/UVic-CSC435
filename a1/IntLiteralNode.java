class IntLiteralNode extends ASTNode {
    private int value;

    public IntLiteralNode(int value) {
        super(0, 0, "int");
        this.value = value;
    }

    @Override
    public void print() {
        System.out.print(value);
    }
}