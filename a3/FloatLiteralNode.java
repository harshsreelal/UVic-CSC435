class FloatLiteralNode extends ASTNode {
    private float value;

    public FloatLiteralNode(int line, int column, float value) {
        super(line, column, "float");
        this.value = value;
    }

    public String getType(SymbolTable table) {
        return "float";
    }

    @Override
    public void print() {
        System.out.print(value);
    }
}