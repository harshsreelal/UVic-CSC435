class BoolLiteralNode extends ASTNode {
    private boolean value;

    public BoolLiteralNode(int line, int column, boolean value) {
        super(line, column, "bool");
        this.value = value;
    }

    public String getType(SymbolTable table) {
        return "boolean";
    }
    
    @Override
    public void print() {
        System.out.print(value);
    }
}