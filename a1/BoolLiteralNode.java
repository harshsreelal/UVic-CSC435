class BoolLiteralNode extends ASTNode {
    private boolean value;

    public BoolLiteralNode(boolean value) {
        super(0, 0, "bool");
        this.value = value;
    }

    @Override
    public void print() {
        System.out.print(value);
    }
}