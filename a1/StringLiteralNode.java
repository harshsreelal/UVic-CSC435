class StringLiteralNode extends ASTNode {
    private String value;

    public StringLiteralNode(String value) {
        super(0, 0, "string");
        this.value = value;
    }

    @Override
    public void print() {
        System.out.print("\"" + value + "\"");
    }
}