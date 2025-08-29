class IntLiteralNode extends ASTNode {
    private int value;

    public IntLiteralNode(int line, int column, int value) {
        super(line, column, "int");
        this.value = value;
    }

    public String getType(SymbolTable table) {
        return "int";
    }

    @Override
    public void print() {
        System.out.print(value);
    }
}