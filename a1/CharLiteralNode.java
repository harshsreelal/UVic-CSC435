class CharLiteralNode extends ASTNode {
    private char value;

    public CharLiteralNode(char value) {
        super(0, 0, "char");
        this.value = value;
    }

    @Override
    public void print() {
        System.out.print("'" + value + "'");
    }
}