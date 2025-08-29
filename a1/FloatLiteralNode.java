class FloatLiteralNode extends ASTNode {
    private float value;

    public FloatLiteralNode(float value) {
        super(0, 0, "float");
        this.value = value;
    }

    @Override
    public void print() {
        System.out.print(value);
    }
}