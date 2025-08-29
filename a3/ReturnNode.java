class ReturnNode extends ASTNode {
    private ASTNode value;

    public ReturnNode(int line, int column, ASTNode value) {
        super(line, column, "return");
        this.value = value;
    }

    public ASTNode getValue() {
        return value;
    }

    @Override
    public void print() {
        System.out.print("    return");
        if (value != null) {
            System.out.print(" ");
            value.print();
        }
        System.out.println(";");
    }
}