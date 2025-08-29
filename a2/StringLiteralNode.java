class StringLiteralNode extends ASTNode {
    private String value;

    public StringLiteralNode(int line, int column, String value) {
        super(line, column, "string");
        this.value = value;
    }

    public String getType(SymbolTable table) {
        return "string";
    }
    
    @Override
    public void print() {
        System.out.print("\"" + value + "\"");
    }
}