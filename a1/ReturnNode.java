class ReturnNode extends ASTNode {
    private ASTNode value;

    public ReturnNode(ASTNode value) {
        super(0, 0, "return");
        this.value = value;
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