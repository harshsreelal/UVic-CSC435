class CharLiteralNode extends ASTNode {
    private char value;

    public CharLiteralNode(int line, int column, char value) {
        super(line, column, "char");
        this.value = value;
    }

    public String getType(SymbolTable table) {
        return "char";
    }
    
    @Override
    public void print() {
        System.out.print("'" + value + "'");
    }
}